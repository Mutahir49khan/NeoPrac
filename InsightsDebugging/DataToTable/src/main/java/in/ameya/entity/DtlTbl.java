package in.ameya.entity;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "DTL_TBL")
public class DtlTbl {
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "dtl_seq")
    @SequenceGenerator(name = "dtl_seq", sequenceName = "DTL_SEQ", allocationSize = 1)
    @Column(name = "DTL_KEY")
    private Long dtlKey;
    
    @Column(name = "HDR_KEY")
    private Long hdrKey;
    
    @Column(name = "TRAN_DATE")
    private Date tranDate;
    
    @Column(name = "VALUE_DATE")
    private Date valueDate;
    
    @Column(name = "POSTING_TIME")
    private Timestamp postingTime;
    
    @Column(name = "TRAN_ID")
    private String tranId;
    
    @Column(name = "TRAN_SRL_NUM")
    private String tranSrlNum;
    
    @Column(name = "TRAN_TYPE")
    private String tranType;
    
    @Column(name = "REVERSAL_STATUS")
    private String reversalStatus;
    
    @Column(name = "TRAN_SUB_TYPE")
    private String tranSubType;
    
    @Column(name = "DEBIT_OR_CREDIT")
    private String debitOrCredit;
    
    @Column(name = "PARTICULARS")
    private String particulars;
    
    @Column(name = "PARTICULARS2")
    private String particulars2;
    
    @Column(name = "PARTICULAR_CODE")
    private String particularCode;
    
    @Column(name = "REPORT_CODE")
    private String reportCode;
    
    @Column(name = "REMARKS")
    private String remarks;
    
    @Column(name = "MODULE_ID")
    private String moduleId;
    
    @Column(name = "CURRENCY")
    private String currency;
    
    @Column(name = "AMOUNT")
    private BigDecimal amount;
    
    @Column(name = "BALANCE")
    private BigDecimal balance;
    
    // Getters and Setters
    public Long getDtlKey() { return dtlKey; }
    public void setDtlKey(Long dtlKey) { this.dtlKey = dtlKey; }
    
    public Long getHdrKey() { return hdrKey; }
    public void setHdrKey(Long hdrKey) { this.hdrKey = hdrKey; }
    
    public Date getTranDate() { return tranDate; }
    public void setTranDate(Date tranDate) { this.tranDate = tranDate; }
    
    public Date getValueDate() { return valueDate; }
    public void setValueDate(Date valueDate) { this.valueDate = valueDate; }
    
    public Timestamp getPostingTime() { return postingTime; }
    public void setPostingTime(Timestamp postingTime) { this.postingTime = postingTime; }
    
    public String getTranId() { return tranId; }
    public void setTranId(String tranId) { this.tranId = tranId; }
    
    public String getTranSrlNum() { return tranSrlNum; }
    public void setTranSrlNum(String tranSrlNum) { this.tranSrlNum = tranSrlNum; }
    
    public String getTranType() { return tranType; }
    public void setTranType(String tranType) { this.tranType = tranType; }
    
    public String getReversalStatus() { return reversalStatus; }
    public void setReversalStatus(String reversalStatus) { this.reversalStatus = reversalStatus; }
    
    public String getTranSubType() { return tranSubType; }
    public void setTranSubType(String tranSubType) { this.tranSubType = tranSubType; }
    
    public String getDebitOrCredit() { return debitOrCredit; }
    public void setDebitOrCredit(String debitOrCredit) { this.debitOrCredit = debitOrCredit; }
    
    public String getParticulars() { return particulars; }
    public void setParticulars(String particulars) { this.particulars = particulars; }
    
    public String getParticulars2() { return particulars2; }
    public void setParticulars2(String particulars2) { this.particulars2 = particulars2; }
    
    public String getParticularCode() { return particularCode; }
    public void setParticularCode(String particularCode) { this.particularCode = particularCode; }
    
    public String getReportCode() { return reportCode; }
    public void setReportCode(String reportCode) { this.reportCode = reportCode; }
    
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    
    public String getModuleId() { return moduleId; }
    public void setModuleId(String moduleId) { this.moduleId = moduleId; }
    
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

}
