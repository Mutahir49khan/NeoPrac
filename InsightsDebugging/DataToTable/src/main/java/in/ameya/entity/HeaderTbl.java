package in.ameya.entity;

import java.math.BigDecimal;
import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "HEADER_TBL")
public class HeaderTbl {
	 
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "hdr_seq")
    @SequenceGenerator(name = "hdr_seq", sequenceName = "HDR_SEQ", allocationSize = 1)
    @Column(name = "HDR_KEY")
    private Long hdrKey;
    
    @Column(name = "TRANS_REFERENCE_NUMBER")
    private String transReferenceNumber;
    
    @Column(name = "ACCOUNT_IDENTIFICATION")
    private String accountIdentification;
    
    @Column(name = "STATEMENT_NUMBER")
    private String statementNumber;
    
    @Column(name = "OPENING_BAL_TRANS_TYPE")
    private String openingBalTransType;
    
    @Column(name = "OPENING_BAL_DATE")
    private Date openingBalDate;
    
    @Column(name = "OPENING_BAL_CURR_CODE")
    private String openingBalCurrCode;
    
    @Column(name = "OPENING_BAL_AMOUNT")
    private BigDecimal openingBalAmount;
    
    @Column(name = "CLOSING_BAL_TRANS_TYPE")
    private String closingBalTransType;
    
    @Column(name = "CLOSING_BAL_DATE")
    private Date closingBalDate;
    
    @Column(name = "CLOSING_BAL_CURR_CODE")
    private String closingBalCurrCode;
    
    @Column(name = "CLOSING_BAL_AMOUNT")
    private BigDecimal closingBalAmount;
    
    @Lob
    @Column(name = "REQUEST")
    private String request;
    
    @Lob
    @Column(name = "RESPONSE")
    private String response;
    
    // Getters and Setters
    public Long getHdrKey() { return hdrKey; }
    public void setHdrKey(Long hdrKey) { this.hdrKey = hdrKey; }
    
    public String getTransReferenceNumber() { return transReferenceNumber; }
    public void setTransReferenceNumber(String transReferenceNumber) { 
        this.transReferenceNumber = transReferenceNumber; 
    }
    
    public String getAccountIdentification() { return accountIdentification; }
    public void setAccountIdentification(String accountIdentification) { 
        this.accountIdentification = accountIdentification; 
    }
    
    public String getStatementNumber() { return statementNumber; }
    public void setStatementNumber(String statementNumber) { 
        this.statementNumber = statementNumber; 
    }
    
    public String getOpeningBalTransType() { return openingBalTransType; }
    public void setOpeningBalTransType(String openingBalTransType) { 
        this.openingBalTransType = openingBalTransType; 
    }
    
    public Date getOpeningBalDate() { return openingBalDate; }
    public void setOpeningBalDate(Date openingBalDate) { 
        this.openingBalDate = openingBalDate; 
    }
    
    public String getOpeningBalCurrCode() { return openingBalCurrCode; }
    public void setOpeningBalCurrCode(String openingBalCurrCode) { 
        this.openingBalCurrCode = openingBalCurrCode; 
    }
    
    public BigDecimal getOpeningBalAmount() { return openingBalAmount; }
    public void setOpeningBalAmount(BigDecimal openingBalAmount) { 
        this.openingBalAmount = openingBalAmount; 
    }
    
    public String getClosingBalTransType() { return closingBalTransType; }
    public void setClosingBalTransType(String closingBalTransType) { 
        this.closingBalTransType = closingBalTransType; 
    }
    
    public Date getClosingBalDate() { return closingBalDate; }
    public void setClosingBalDate(Date closingBalDate) { 
        this.closingBalDate = closingBalDate; 
    }
    
    public String getClosingBalCurrCode() { return closingBalCurrCode; }
    public void setClosingBalCurrCode(String closingBalCurrCode) { 
        this.closingBalCurrCode = closingBalCurrCode; 
    }
    
    public BigDecimal getClosingBalAmount() { return closingBalAmount; }
    public void setClosingBalAmount(BigDecimal closingBalAmount) { 
        this.closingBalAmount = closingBalAmount; 
    }
    
    public String getRequest() { return request; }
    public void setRequest(String request) { this.request = request; }
    
    public String getResponse() { return response; }
    public void setResponse(String response) { this.response = response; }
}
	

