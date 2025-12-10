package in.ameya.service;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;

import in.ameya.entity.DtlTbl;
import in.ameya.entity.HeaderTbl;
import in.ameya.repository.DetailRepository;
import in.ameya.repository.HeaderRepository;
import jakarta.transaction.Transactional;

@Service
public class StatementService {
	 @Autowired
	    private RestTemplate restTemplate;
	    
	    @Autowired
	    private HeaderRepository headerRepository;
	    
	    @Autowired
	    private DetailRepository detailRepository;
	    
	    @Transactional
	    public Map<String, Object> fetchAndStoreStatement(String accountId, String fromDate, String toDate) throws Exception {
	        
			/*
			 * // Build URL String url = String.format(
			 * "http://coreuatdc-daapi.indusind.com:20392/balsrv/accounts/%s/statement?fromDate=%s&toDate=%s",
			 * accountId, fromDate, toDate );
			 * 
			Call external API ObjectMapper mapper = new ObjectMapper(); String
			 * responseJson = restTemplate.getForObject(url, String.class);
			 */
	    	//Call external API 
	    	ObjectMapper mapper = new ObjectMapper();
	    	String responseJson="""
	    			{
	    			  "accountId": "201002262957",
	    			  "acid": "AC1234567890",
	    			  "currency": "INR",
	    			  "ledgerBalance": 50000.75,
	    			  "closingBalance": 65000.25,
	    			  "transactions": [
	    			    {
	    			      "tranDate": "2025-03-05",
	    			      "valueDate": "2025-03-05",
	    			      "postingTime": "2025-03-05T10:30:00",
	    			      "tranId": "TXN001",
	    			      "tranSrlNum": "001",
	    			      "tranType": "CR",
	    			      "reversalStatus": "N",
	    			      "tranSubType": "NEFT",
	    			      "debitOrCredit": "CREDIT",
	    			      "particulars": "Salary Credit",
	    			      "particulars2": "ABC Corp Pvt Ltd",
	    			      "particularCode": "SAL",
	    			      "reportCode": "RPT001",
	    			      "remarks": "Monthly Salary",
	    			      "moduleId": "PAYROLL",
	    			      "currency": "INR",
	    			      "amount": 15000.50,
	    			      "balance": 65000.25
	    			    },
	    			    {
	    			      "tranDate": "2025-03-10",
	    			      "valueDate": "2025-03-10",
	    			      "postingTime": "2025-03-10T14:45:00",
	    			      "tranId": "TXN002",
	    			      "tranSrlNum": "002",
	    			      "tranType": "DR",
	    			      "reversalStatus": "N",
	    			      "tranSubType": "ATM",
	    			      "debitOrCredit": "DEBIT",
	    			      "particulars": "ATM Withdrawal",
	    			      "particulars2": "IndusInd ATM - MG Road",
	    			      "particularCode": "ATM",
	    			      "reportCode": "RPT002",
	    			      "remarks": "Cash Withdrawal",
	    			      "moduleId": "ATM",
	    			      "currency": "INR",
	    			      "amount": 5000.00,
	    			      "balance": 60000.25
	    			    }
	    			  ]
	    			}
	    			""";

	        Map<String, Object> apiResponse = mapper.readValue(responseJson, Map.class);
	        System.out.println(apiResponse);
	        
	        // Create request log
	        Map<String, Object> requestLog = new HashMap<>();
	        requestLog.put("accountId", accountId);
	        requestLog.put("fromDate", fromDate);
	        requestLog.put("toDate", toDate);
	        //requestLog.put("url", url);
	        String requestJson = mapper.writeValueAsString(requestLog);
	        
	        // Save Header
	        HeaderTbl header = new HeaderTbl();
	        header.setTransReferenceNumber(accountId + "_" + fromDate + "_" + toDate);
	        header.setAccountIdentification((String) apiResponse.get("accountId"));
	        header.setStatementNumber((String) apiResponse.get("acid"));
	        
	        // Opening Balance (using ledgerBalance as opening)
	        header.setOpeningBalTransType("OPENING");
	        header.setOpeningBalDate(Date.valueOf(fromDate));
	        header.setOpeningBalCurrCode((String) apiResponse.get("currency"));
	        header.setOpeningBalAmount(new BigDecimal(apiResponse.get("ledgerBalance").toString()));
	        
	        // Closing Balance
	        header.setClosingBalTransType("CLOSING");
	        header.setClosingBalDate(Date.valueOf(toDate));
	        header.setClosingBalCurrCode((String) apiResponse.get("currency"));
	        header.setClosingBalAmount(new BigDecimal(apiResponse.get("closingBalance").toString()));
	        
	        header.setRequest(requestJson);
	        header.setResponse(responseJson);
	        header = headerRepository.save(header);
	        
	        // Save Details
	        List<Map<String, Object>> transactions = (List) apiResponse.get("transactions");
	        int transactionCount = 0;
	        
	        if (transactions != null) {
	            for (Map<String, Object> txn : transactions) {
	                DtlTbl detail = new DtlTbl();
	                detail.setHdrKey(header.getHdrKey());
	                
	                // Parse dates
	                String tranDateStr = (String) txn.get("tranDate");
	                detail.setTranDate(Date.valueOf(tranDateStr));
	                
	                String valueDateStr = (String) txn.get("valueDate");
	                detail.setValueDate(Date.valueOf(valueDateStr));
	                
	                String postingTimeStr = ((String) txn.get("postingTime")).replace("T", " ");
	                detail.setPostingTime(Timestamp.valueOf(postingTimeStr));
	                
	                detail.setTranId((String) txn.get("tranId"));
	                detail.setTranSrlNum((String) txn.get("tranSrlNum"));
	                detail.setTranType((String) txn.get("tranType"));
	                detail.setReversalStatus((String) txn.get("reversalStatus"));
	                detail.setTranSubType((String) txn.get("tranSubType"));
	                detail.setDebitOrCredit((String) txn.get("debitOrCredit"));
	                detail.setParticulars((String) txn.get("particulars"));
	                detail.setParticulars2((String) txn.get("particulars2"));
	                detail.setParticularCode((String) txn.get("particularCode"));
	                detail.setReportCode((String) txn.get("reportCode"));
	                detail.setRemarks((String) txn.get("remarks"));
	                detail.setModuleId((String) txn.get("moduleId"));
	                detail.setCurrency((String) txn.get("currency"));
	                detail.setAmount(new BigDecimal(txn.get("amount").toString()));
	                detail.setBalance(new BigDecimal(txn.get("balance").toString()));
	                
	                detailRepository.save(detail);
	                transactionCount++;
	            }
	        }
	        
	        // Return response
	        Map<String, Object> result = new HashMap<>();
	        result.put("status", "SUCCESS");
	        result.put("hdrKey", header.getHdrKey());
	        result.put("accountId", accountId);
	        result.put("transactionsCount", transactionCount);
	        result.put("message", "Statement fetched and stored successfully");
	        
	        return result;
	    }

}
