// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.domain20180129.models;

import com.aliyun.tea.*;

public class QueryTransferInByInstanceIdResponseBody extends TeaModel {
    /**
     * <p>The domain name.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("DomainName")
    public String domainName;

    /**
     * <p>The email address to which the domain name transfer-in confirmation email is sent.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:username@example.com">username@example.com</a></p>
     */
    @NameInMap("Email")
    public String email;

    /**
     * <p>The time when the domain name transfer-in expires. The time format varies based on the site and the Lang parameter. For the Chinese site, the format is yyyy-MM-dd HH:mm:ss, and the default time zone of the service runtime is used. For the international site, if Lang is set to zh, the format is yyyy-MM-dd HH:mm:ss (UTC). If Lang is set to en or other values, the format is MMM dd,yyyy HH:mm:ss (UTC).</p>
     * 
     * <strong>example:</strong>
     * <p>2018-03-28 00:41:42</p>
     */
    @NameInMap("ExpirationDate")
    public String expirationDate;

    /**
     * <p>The timestamp when the transfer-in expires.</p>
     * 
     * <strong>example:</strong>
     * <p>1514428524669</p>
     */
    @NameInMap("ExpirationDateLong")
    public Long expirationDateLong;

    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>S20181T0WLI85212</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The time when the transfer-in information was updated. The time format varies based on the site and the Lang parameter. For the Chinese site, the format is yyyy-MM-dd HH:mm:ss, and the default time zone of the service runtime is used. For the international site, if Lang is set to zh, the format is yyyy-MM-dd HH:mm:ss (UTC). If Lang is set to en or other values, the format is MMM dd,yyyy HH:mm:ss (UTC).</p>
     * 
     * <strong>example:</strong>
     * <p>2018-03-28 00:41:42</p>
     */
    @NameInMap("ModificationDate")
    public String modificationDate;

    /**
     * <p>The timestamp when the transfer-in information was updated.</p>
     * 
     * <strong>example:</strong>
     * <p>1514428524669</p>
     */
    @NameInMap("ModificationDateLong")
    public Long modificationDateLong;

    /**
     * <p>Specifies whether email verification is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("NeedMailCheck")
    public Boolean needMailCheck;

    /**
     * <p>The type of the progress bar for the transfer process. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Both email verification and naming review are required.</li>
     * <li><strong>1</strong>: Email verification is required, but naming review is not required.</li>
     * <li><strong>2</strong>: Naming review is required, but email verification is not required.</li>
     * <li><strong>3</strong>: Neither email verification nor naming review is required.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("ProgressBarType")
    public Integer progressBarType;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>AF7D4DCE-0776-47F2-A9B2-6FB85A87AA60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The error code for the failure cause when the transfer fails. Valid values:</p>
     * <ul>
     * <li><strong>clientCancelled</strong>: You canceled the domain name transfer-in.</li>
     * <li><strong>clientRejected</strong>: The original domain name registrar rejected the domain name transfer-in, or you rejected the transfer-in through the original registrar.</li>
     * <li><strong>serverCancelled</strong>: The registry canceled the transfer-in.</li>
     * <li><strong>transferProhibited</strong>: The domain name is in the transfer-prohibited status.</li>
     * <li><strong>transferExpired</strong>: You did not complete the transfer-in confirmation within the validity period.</li>
     * <li><strong>nameVerificationFailed</strong>: The domain name failed the naming review.</li>
     * <li><strong>transferSubmitted</strong>: Another user has already submitted a transfer-in request for the domain name.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>clientCancelled</p>
     */
    @NameInMap("ResultCode")
    public String resultCode;

    /**
     * <p>The time when the transfer succeeded or failed. The time format varies based on the site and the Lang parameter. For the Chinese site, the format is yyyy-MM-dd HH:mm:ss, and the default time zone of the service runtime is used. For the international site, if Lang is set to zh, the format is yyyy-MM-dd HH:mm:ss (UTC). If Lang is set to en or other values, the format is MMM dd,yyyy HH:mm:ss (UTC).</p>
     * 
     * <strong>example:</strong>
     * <p>2018-03-28 00:41:42</p>
     */
    @NameInMap("ResultDate")
    public String resultDate;

    /**
     * <p>The timestamp when the transfer succeeded or failed.</p>
     * 
     * <strong>example:</strong>
     * <p>1514428524669</p>
     */
    @NameInMap("ResultDateLong")
    public Long resultDateLong;

    /**
     * <p>The description of the failure cause when the transfer fails.</p>
     * 
     * <strong>example:</strong>
     * <p>You canceled this domain name transfer-in</p>
     */
    @NameInMap("ResultMsg")
    public String resultMsg;

    /**
     * <p>The transfer status. Valid values:</p>
     * <ul>
     * <li><strong>INIT</strong>: The transfer-in is submitted.</li>
     * <li><strong>AUTHORIZATION</strong>: The transfer-in is authorized (email verification).</li>
     * <li><strong>NAME_VERIFICATION</strong>: The naming review is in progress.</li>
     * <li><strong>PASSWORD_VERIFICATION</strong>: The transfer authorization code is being verified.</li>
     * <li><strong>PENDING</strong>: The transfer-in is being processed.</li>
     * <li><strong>SUCCESS</strong>: The transfer-in succeeds.</li>
     * <li><strong>FAIL</strong>: The transfer-in fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("SimpleTransferInStatus")
    public String simpleTransferInStatus;

    /**
     * <p>The detailed status of the domain name transfer-in. Valid values:</p>
     * <ul>
     * <li><strong>10</strong>: Initial status.</li>
     * <li><strong>11</strong>: The email verification token link is sent.</li>
     * <li><strong>19</strong>: The token link is verified.</li>
     * <li><strong>20</strong>: The naming review is submitted.</li>
     * <li><strong>21</strong>: The naming review fails.</li>
     * <li><strong>29</strong>: The naming review succeeds.</li>
     * <li><strong>31</strong>: The transfer authorization code is incorrect.</li>
     * <li><strong>39</strong>: The transfer-in is successfully submitted.</li>
     * <li><strong>50</strong>: The customer cancels the transfer-in.</li>
     * <li><strong>51</strong>: The transfer-in fails.</li>
     * <li><strong>52</strong>: The transfer-in expires.</li>
     * <li><strong>59</strong>: The transfer-in succeeds.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>11</p>
     */
    @NameInMap("Status")
    public Integer status;

    /**
     * <p>The time when the transfer request was submitted. The time format varies based on the site and the Lang parameter. For the Chinese site, the format is yyyy-MM-dd HH:mm:ss, and the default time zone of the service runtime is used. For the international site, if Lang is set to zh, the format is yyyy-MM-dd HH:mm:ss (UTC). If Lang is set to en or other values, the format is MMM dd,yyyy HH:mm:ss (UTC).</p>
     * 
     * <strong>example:</strong>
     * <p>2018-03-28 00:41:42</p>
     */
    @NameInMap("SubmissionDate")
    public String submissionDate;

    /**
     * <p>The timestamp when the transfer request was submitted.</p>
     * 
     * <strong>example:</strong>
     * <p>1514428524669</p>
     */
    @NameInMap("SubmissionDateLong")
    public Long submissionDateLong;

    /**
     * <p>The time when the transfer authorization code was successfully submitted. The time format varies based on the site and the Lang parameter. For the Chinese site, the format is yyyy-MM-dd HH:mm:ss, and the default time zone of the service runtime is used. For the international site, if Lang is set to zh, the format is yyyy-MM-dd HH:mm:ss (UTC). If Lang is set to en or other values, the format is MMM dd,yyyy HH:mm:ss (UTC).</p>
     * 
     * <strong>example:</strong>
     * <p>2018-03-28 00:41:42</p>
     */
    @NameInMap("TransferAuthorizationCodeSubmissionDate")
    public String transferAuthorizationCodeSubmissionDate;

    /**
     * <p>The timestamp when the transfer authorization code was successfully submitted.</p>
     * 
     * <strong>example:</strong>
     * <p>1514428524669</p>
     */
    @NameInMap("TransferAuthorizationCodeSubmissionDateLong")
    public Long transferAuthorizationCodeSubmissionDateLong;

    /**
     * <p>The user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("UserId")
    public String userId;

    /**
     * <p>Specifies whether the email address of the domain name registrant is obtained through WHOIS lookup. If the domain name transfer-in is in the authorization (email verification) stage and this field is set to <strong>false</strong>, the email address of the domain name registrant is not obtained through WHOIS lookup, and manual processing is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("WhoisMailStatus")
    public Boolean whoisMailStatus;

    public static QueryTransferInByInstanceIdResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryTransferInByInstanceIdResponseBody self = new QueryTransferInByInstanceIdResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryTransferInByInstanceIdResponseBody setDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }
    public String getDomainName() {
        return this.domainName;
    }

    public QueryTransferInByInstanceIdResponseBody setEmail(String email) {
        this.email = email;
        return this;
    }
    public String getEmail() {
        return this.email;
    }

    public QueryTransferInByInstanceIdResponseBody setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
        return this;
    }
    public String getExpirationDate() {
        return this.expirationDate;
    }

    public QueryTransferInByInstanceIdResponseBody setExpirationDateLong(Long expirationDateLong) {
        this.expirationDateLong = expirationDateLong;
        return this;
    }
    public Long getExpirationDateLong() {
        return this.expirationDateLong;
    }

    public QueryTransferInByInstanceIdResponseBody setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public QueryTransferInByInstanceIdResponseBody setModificationDate(String modificationDate) {
        this.modificationDate = modificationDate;
        return this;
    }
    public String getModificationDate() {
        return this.modificationDate;
    }

    public QueryTransferInByInstanceIdResponseBody setModificationDateLong(Long modificationDateLong) {
        this.modificationDateLong = modificationDateLong;
        return this;
    }
    public Long getModificationDateLong() {
        return this.modificationDateLong;
    }

    public QueryTransferInByInstanceIdResponseBody setNeedMailCheck(Boolean needMailCheck) {
        this.needMailCheck = needMailCheck;
        return this;
    }
    public Boolean getNeedMailCheck() {
        return this.needMailCheck;
    }

    public QueryTransferInByInstanceIdResponseBody setProgressBarType(Integer progressBarType) {
        this.progressBarType = progressBarType;
        return this;
    }
    public Integer getProgressBarType() {
        return this.progressBarType;
    }

    public QueryTransferInByInstanceIdResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryTransferInByInstanceIdResponseBody setResultCode(String resultCode) {
        this.resultCode = resultCode;
        return this;
    }
    public String getResultCode() {
        return this.resultCode;
    }

    public QueryTransferInByInstanceIdResponseBody setResultDate(String resultDate) {
        this.resultDate = resultDate;
        return this;
    }
    public String getResultDate() {
        return this.resultDate;
    }

    public QueryTransferInByInstanceIdResponseBody setResultDateLong(Long resultDateLong) {
        this.resultDateLong = resultDateLong;
        return this;
    }
    public Long getResultDateLong() {
        return this.resultDateLong;
    }

    public QueryTransferInByInstanceIdResponseBody setResultMsg(String resultMsg) {
        this.resultMsg = resultMsg;
        return this;
    }
    public String getResultMsg() {
        return this.resultMsg;
    }

    public QueryTransferInByInstanceIdResponseBody setSimpleTransferInStatus(String simpleTransferInStatus) {
        this.simpleTransferInStatus = simpleTransferInStatus;
        return this;
    }
    public String getSimpleTransferInStatus() {
        return this.simpleTransferInStatus;
    }

    public QueryTransferInByInstanceIdResponseBody setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

    public QueryTransferInByInstanceIdResponseBody setSubmissionDate(String submissionDate) {
        this.submissionDate = submissionDate;
        return this;
    }
    public String getSubmissionDate() {
        return this.submissionDate;
    }

    public QueryTransferInByInstanceIdResponseBody setSubmissionDateLong(Long submissionDateLong) {
        this.submissionDateLong = submissionDateLong;
        return this;
    }
    public Long getSubmissionDateLong() {
        return this.submissionDateLong;
    }

    public QueryTransferInByInstanceIdResponseBody setTransferAuthorizationCodeSubmissionDate(String transferAuthorizationCodeSubmissionDate) {
        this.transferAuthorizationCodeSubmissionDate = transferAuthorizationCodeSubmissionDate;
        return this;
    }
    public String getTransferAuthorizationCodeSubmissionDate() {
        return this.transferAuthorizationCodeSubmissionDate;
    }

    public QueryTransferInByInstanceIdResponseBody setTransferAuthorizationCodeSubmissionDateLong(Long transferAuthorizationCodeSubmissionDateLong) {
        this.transferAuthorizationCodeSubmissionDateLong = transferAuthorizationCodeSubmissionDateLong;
        return this;
    }
    public Long getTransferAuthorizationCodeSubmissionDateLong() {
        return this.transferAuthorizationCodeSubmissionDateLong;
    }

    public QueryTransferInByInstanceIdResponseBody setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public QueryTransferInByInstanceIdResponseBody setWhoisMailStatus(Boolean whoisMailStatus) {
        this.whoisMailStatus = whoisMailStatus;
        return this;
    }
    public Boolean getWhoisMailStatus() {
        return this.whoisMailStatus;
    }

}
