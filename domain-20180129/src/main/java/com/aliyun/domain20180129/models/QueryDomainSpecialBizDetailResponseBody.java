// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.domain20180129.models;

import com.aliyun.tea.*;

public class QueryDomainSpecialBizDetailResponseBody extends TeaModel {
    /**
     * <p>Indicates whether retries are allowed.</p>
     * 
     * <strong>example:</strong>
     * <p>False</p>
     */
    @NameInMap("AllowRetry")
    public Boolean allowRetry;

    /**
     * <p>The name of the application that generated the error code.</p>
     * 
     * <strong>example:</strong>
     * <p>test-com</p>
     */
    @NameInMap("AppName")
    public String appName;

    /**
     * <p>The dynamic error code.</p>
     * 
     * <strong>example:</strong>
     * <p>PARAMETER.ILLEGALL</p>
     */
    @NameInMap("DynamicCode")
    public String dynamicCode;

    /**
     * <p>The dynamic error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Parameter[%s] is required.</p>
     */
    @NameInMap("DynamicMessage")
    public String dynamicMessage;

    /**
     * <p>The array of returned error parameters.</p>
     */
    @NameInMap("ErrorArgs")
    public java.util.List<?> errorArgs;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid parameter</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>110001</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The response object.</p>
     */
    @NameInMap("Module")
    public QueryDomainSpecialBizDetailResponseBodyModule module;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A83E1D74-E46B-505C-947A-8C6B7E41C011</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The call was successful.</li>
     * <li><strong>false</strong>: The call failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>Indicates whether the request is processed synchronously.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Synchro")
    public Boolean synchro;

    public static QueryDomainSpecialBizDetailResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryDomainSpecialBizDetailResponseBody self = new QueryDomainSpecialBizDetailResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryDomainSpecialBizDetailResponseBody setAllowRetry(Boolean allowRetry) {
        this.allowRetry = allowRetry;
        return this;
    }
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    public QueryDomainSpecialBizDetailResponseBody setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public QueryDomainSpecialBizDetailResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public QueryDomainSpecialBizDetailResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public QueryDomainSpecialBizDetailResponseBody setErrorArgs(java.util.List<?> errorArgs) {
        this.errorArgs = errorArgs;
        return this;
    }
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    public QueryDomainSpecialBizDetailResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public QueryDomainSpecialBizDetailResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public QueryDomainSpecialBizDetailResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public QueryDomainSpecialBizDetailResponseBody setModule(QueryDomainSpecialBizDetailResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public QueryDomainSpecialBizDetailResponseBodyModule getModule() {
        return this.module;
    }

    public QueryDomainSpecialBizDetailResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryDomainSpecialBizDetailResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public QueryDomainSpecialBizDetailResponseBody setSynchro(Boolean synchro) {
        this.synchro = synchro;
        return this;
    }
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static class QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact extends TeaModel {
        /**
         * <p>The service ID.</p>
         * 
         * <strong>example:</strong>
         * <p>258</p>
         */
        @NameInMap("BizId")
        public Long bizId;

        /**
         * <p>The city.</p>
         * 
         * <strong>example:</strong>
         * <p>Anshan</p>
         */
        @NameInMap("CCity")
        public String CCity;

        /**
         * <p>The organization name.</p>
         * 
         * <strong>example:</strong>
         * <p>Hebei Yidi Pipeline Manufacturing Co., Ltd</p>
         */
        @NameInMap("CCompany")
        public String CCompany;

        /**
         * <p>The country code.</p>
         * 
         * <strong>example:</strong>
         * <p>CN</p>
         */
        @NameInMap("CCountry")
        public String CCountry;

        /**
         * <p>The contact name.</p>
         * 
         * <strong>example:</strong>
         * <p>Tong Dawei</p>
         */
        @NameInMap("CName")
        public String CName;

        /**
         * <p>The province.</p>
         * 
         * <strong>example:</strong>
         * <p>Liaoning</p>
         */
        @NameInMap("CProvince")
        public String CProvince;

        /**
         * <p>The address.</p>
         * 
         * <strong>example:</strong>
         * <p>No. 59-4 Xinkai Street, Tiexi District</p>
         */
        @NameInMap("CVenu")
        public String CVenu;

        /**
         * <p>The city in English.</p>
         * 
         * <strong>example:</strong>
         * <p>an shan Shi</p>
         */
        @NameInMap("ECity")
        public String ECity;

        /**
         * <p>The organization name in English.</p>
         * 
         * <strong>example:</strong>
         * <p>hebeihuiheguandaozhizaoyouxiangongsi</p>
         */
        @NameInMap("ECompany")
        public String ECompany;

        /**
         * <p>The contact name in English.</p>
         * 
         * <strong>example:</strong>
         * <p>tong da wei</p>
         */
        @NameInMap("EName")
        public String EName;

        /**
         * <p>The province in English.</p>
         * 
         * <strong>example:</strong>
         * <p>liao ning</p>
         */
        @NameInMap("EProvince")
        public String EProvince;

        /**
         * <p>The address in English.</p>
         * 
         * <strong>example:</strong>
         * <p>tie xi qu xin kai jie 59-4 hao</p>
         */
        @NameInMap("EVenu")
        public String EVenu;

        /**
         * <p>The email address.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:username@example.com">username@example.com</a></p>
         */
        @NameInMap("Email")
        public String email;

        /**
         * <p>The extended information.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;bid&quot;:123456}</p>
         */
        @NameInMap("Extend")
        public String extend;

        /**
         * <p>The country code of the fax number.</p>
         * 
         * <strong>example:</strong>
         * <p>86</p>
         */
        @NameInMap("FaxArea")
        public String faxArea;

        /**
         * <p>The fax extension number.</p>
         * 
         * <strong>example:</strong>
         * <p>61284565</p>
         */
        @NameInMap("FaxExt")
        public String faxExt;

        /**
         * <p>The area code and fax or mobile phone number.</p>
         * 
         * <strong>example:</strong>
         * <p>16604121234</p>
         */
        @NameInMap("FaxMain")
        public String faxMain;

        /**
         * <p>The mobile phone number.</p>
         * 
         * <strong>example:</strong>
         * <p>156********</p>
         */
        @NameInMap("Mobile")
        public String mobile;

        /**
         * <p>The postal code.</p>
         * 
         * <strong>example:</strong>
         * <p>100000</p>
         */
        @NameInMap("Postalcode")
        public String postalcode;

        /**
         * <p>The registrant type. Valid values:</p>
         * <ul>
         * <li>1: Individual.</li>
         * <li>2: Enterprise.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RegType")
        public Integer regType;

        /**
         * <p>The registrant ID.</p>
         * 
         * <strong>example:</strong>
         * <p>121000002****</p>
         */
        @NameInMap("RegistrantId")
        public String registrantId;

        /**
         * <p>The country code of the phone number.</p>
         * 
         * <strong>example:</strong>
         * <p>86</p>
         */
        @NameInMap("TelArea")
        public String telArea;

        /**
         * <p>The phone extension number.</p>
         * 
         * <strong>example:</strong>
         * <p>61284565</p>
         */
        @NameInMap("TelExt")
        public String telExt;

        /**
         * <p>The area code and landline or mobile phone number.</p>
         * 
         * <strong>example:</strong>
         * <p>16604121234</p>
         */
        @NameInMap("TelMain")
        public String telMain;

        /**
         * <p>The VSP contact ID.</p>
         * 
         * <strong>example:</strong>
         * <p>121000001****</p>
         */
        @NameInMap("VspContactId")
        public String vspContactId;

        public static QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact build(java.util.Map<String, ?> map) throws Exception {
            QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact self = new QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact();
            return TeaModel.build(map, self);
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setBizId(Long bizId) {
            this.bizId = bizId;
            return this;
        }
        public Long getBizId() {
            return this.bizId;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setCCity(String CCity) {
            this.CCity = CCity;
            return this;
        }
        public String getCCity() {
            return this.CCity;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setCCompany(String CCompany) {
            this.CCompany = CCompany;
            return this;
        }
        public String getCCompany() {
            return this.CCompany;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setCCountry(String CCountry) {
            this.CCountry = CCountry;
            return this;
        }
        public String getCCountry() {
            return this.CCountry;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setCName(String CName) {
            this.CName = CName;
            return this;
        }
        public String getCName() {
            return this.CName;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setCProvince(String CProvince) {
            this.CProvince = CProvince;
            return this;
        }
        public String getCProvince() {
            return this.CProvince;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setCVenu(String CVenu) {
            this.CVenu = CVenu;
            return this;
        }
        public String getCVenu() {
            return this.CVenu;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setECity(String ECity) {
            this.ECity = ECity;
            return this;
        }
        public String getECity() {
            return this.ECity;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setECompany(String ECompany) {
            this.ECompany = ECompany;
            return this;
        }
        public String getECompany() {
            return this.ECompany;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setEName(String EName) {
            this.EName = EName;
            return this;
        }
        public String getEName() {
            return this.EName;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setEProvince(String EProvince) {
            this.EProvince = EProvince;
            return this;
        }
        public String getEProvince() {
            return this.EProvince;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setEVenu(String EVenu) {
            this.EVenu = EVenu;
            return this;
        }
        public String getEVenu() {
            return this.EVenu;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setEmail(String email) {
            this.email = email;
            return this;
        }
        public String getEmail() {
            return this.email;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setExtend(String extend) {
            this.extend = extend;
            return this;
        }
        public String getExtend() {
            return this.extend;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setFaxArea(String faxArea) {
            this.faxArea = faxArea;
            return this;
        }
        public String getFaxArea() {
            return this.faxArea;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setFaxExt(String faxExt) {
            this.faxExt = faxExt;
            return this;
        }
        public String getFaxExt() {
            return this.faxExt;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setFaxMain(String faxMain) {
            this.faxMain = faxMain;
            return this;
        }
        public String getFaxMain() {
            return this.faxMain;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setMobile(String mobile) {
            this.mobile = mobile;
            return this;
        }
        public String getMobile() {
            return this.mobile;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setPostalcode(String postalcode) {
            this.postalcode = postalcode;
            return this;
        }
        public String getPostalcode() {
            return this.postalcode;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setRegType(Integer regType) {
            this.regType = regType;
            return this;
        }
        public Integer getRegType() {
            return this.regType;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setRegistrantId(String registrantId) {
            this.registrantId = registrantId;
            return this;
        }
        public String getRegistrantId() {
            return this.registrantId;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setTelArea(String telArea) {
            this.telArea = telArea;
            return this;
        }
        public String getTelArea() {
            return this.telArea;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setTelExt(String telExt) {
            this.telExt = telExt;
            return this;
        }
        public String getTelExt() {
            return this.telExt;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setTelMain(String telMain) {
            this.telMain = telMain;
            return this;
        }
        public String getTelMain() {
            return this.telMain;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact setVspContactId(String vspContactId) {
            this.vspContactId = vspContactId;
            return this;
        }
        public String getVspContactId() {
            return this.vspContactId;
        }

    }

    public static class QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizCredentials extends TeaModel {
        /**
         * <p>The associated process ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("BizId")
        public Long bizId;

        /**
         * <p>The certificate number.</p>
         * 
         * <strong>example:</strong>
         * <p>4111111111111110**</p>
         */
        @NameInMap("CredentialNo")
        public String credentialNo;

        /**
         * <p>The certificate type.</p>
         * 
         * <strong>example:</strong>
         * <p>SFZ</p>
         */
        @NameInMap("CredentialType")
        public String credentialType;

        /**
         * <p>The certificate URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://test.oss-cn-hangzhou.aliyuncs.com/20170522/1219541161213057_070445190.jpg">http://test.oss-cn-hangzhou.aliyuncs.com/20170522/1219541161213057_070445190.jpg</a></p>
         */
        @NameInMap("CredentialUrl")
        public String credentialUrl;

        /**
         * <p>The domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>test003.cn</p>
         */
        @NameInMap("DomainName")
        public String domainName;

        /**
         * <p>Indicates whether the certificate belongs to the registrant.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("HolderCert")
        public Integer holderCert;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>S20172315BJ37809</p>
         */
        @NameInMap("SaleId")
        public String saleId;

        public static QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizCredentials build(java.util.Map<String, ?> map) throws Exception {
            QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizCredentials self = new QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizCredentials();
            return TeaModel.build(map, self);
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizCredentials setBizId(Long bizId) {
            this.bizId = bizId;
            return this;
        }
        public Long getBizId() {
            return this.bizId;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizCredentials setCredentialNo(String credentialNo) {
            this.credentialNo = credentialNo;
            return this;
        }
        public String getCredentialNo() {
            return this.credentialNo;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizCredentials setCredentialType(String credentialType) {
            this.credentialType = credentialType;
            return this;
        }
        public String getCredentialType() {
            return this.credentialType;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizCredentials setCredentialUrl(String credentialUrl) {
            this.credentialUrl = credentialUrl;
            return this;
        }
        public String getCredentialUrl() {
            return this.credentialUrl;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizCredentials setDomainName(String domainName) {
            this.domainName = domainName;
            return this;
        }
        public String getDomainName() {
            return this.domainName;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizCredentials setHolderCert(Integer holderCert) {
            this.holderCert = holderCert;
            return this;
        }
        public Integer getHolderCert() {
            return this.holderCert;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizCredentials setSaleId(String saleId) {
            this.saleId = saleId;
            return this;
        }
        public String getSaleId() {
            return this.saleId;
        }

    }

    public static class QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult extends TeaModel {
        /**
         * <p>The charge type.</p>
         * 
         * <strong>example:</strong>
         * <p>activate</p>
         */
        @NameInMap("ActionType")
        public String actionType;

        /**
         * <p>The order amount.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0</p>
         */
        @NameInMap("OrderAmount")
        public Double orderAmount;

        /**
         * <p>The currency.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("OrderCurrency")
        public String orderCurrency;

        /**
         * <p>The order ID.</p>
         * 
         * <strong>example:</strong>
         * <p>S201601060123456</p>
         */
        @NameInMap("OrderId")
        public String orderId;

        /**
         * <p>The order status.</p>
         * 
         * <strong>example:</strong>
         * <p>ORDER_WAIT_PAY</p>
         */
        @NameInMap("OrderStatus")
        public String orderStatus;

        /**
         * <p>The time when the order was placed. The time is displayed in ISO 8601 format in UTC, such as 2023-09-19T14:28Z.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-09-19T14:28Z</p>
         */
        @NameInMap("OrderTime")
        public String orderTime;

        /**
         * <p>The validity period in years.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OrderYear")
        public Integer orderYear;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>S201601063418719</p>
         */
        @NameInMap("SaleId")
        public String saleId;

        /**
         * <p>The sub-order ID.</p>
         * 
         * <strong>example:</strong>
         * <p>S201601061234567</p>
         */
        @NameInMap("SubOrderId")
        public String subOrderId;

        public static QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult build(java.util.Map<String, ?> map) throws Exception {
            QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult self = new QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult();
            return TeaModel.build(map, self);
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult setActionType(String actionType) {
            this.actionType = actionType;
            return this;
        }
        public String getActionType() {
            return this.actionType;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult setOrderAmount(Double orderAmount) {
            this.orderAmount = orderAmount;
            return this;
        }
        public Double getOrderAmount() {
            return this.orderAmount;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult setOrderCurrency(String orderCurrency) {
            this.orderCurrency = orderCurrency;
            return this;
        }
        public String getOrderCurrency() {
            return this.orderCurrency;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult setOrderId(String orderId) {
            this.orderId = orderId;
            return this;
        }
        public String getOrderId() {
            return this.orderId;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult setOrderStatus(String orderStatus) {
            this.orderStatus = orderStatus;
            return this;
        }
        public String getOrderStatus() {
            return this.orderStatus;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult setOrderTime(String orderTime) {
            this.orderTime = orderTime;
            return this;
        }
        public String getOrderTime() {
            return this.orderTime;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult setOrderYear(Integer orderYear) {
            this.orderYear = orderYear;
            return this;
        }
        public Integer getOrderYear() {
            return this.orderYear;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult setSaleId(String saleId) {
            this.saleId = saleId;
            return this;
        }
        public String getSaleId() {
            return this.saleId;
        }

        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult setSubOrderId(String subOrderId) {
            this.subOrderId = subOrderId;
            return this;
        }
        public String getSubOrderId() {
            return this.subOrderId;
        }

    }

    public static class QueryDomainSpecialBizDetailResponseBodyModule extends TeaModel {
        /**
         * <p>The review message.</p>
         * 
         * <strong>example:</strong>
         * <p>Approved</p>
         */
        @NameInMap("AuditMsg")
        public String auditMsg;

        /**
         * <p>The business name.</p>
         * 
         * <strong>example:</strong>
         * <p>GOV.CN domain name registration (test003.cn)</p>
         */
        @NameInMap("BizName")
        public String bizName;

        /**
         * <p>The business number.</p>
         * 
         * <strong>example:</strong>
         * <p>A83E1D74-E46B-505C-947A-8C6B7E41C012</p>
         */
        @NameInMap("BizNo")
        public String bizNo;

        /**
         * <p>The business status.</p>
         * 
         * <strong>example:</strong>
         * <p>REGISTRANT_VSP_AUDIT_SUCCESS</p>
         */
        @NameInMap("BizStatus")
        public String bizStatus;

        /**
         * <p>The business type.</p>
         * 
         * <strong>example:</strong>
         * <p>govRegister</p>
         */
        @NameInMap("BizType")
        public String bizType;

        /**
         * <p>The creation time. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1673926270000</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>test003.cn</p>
         */
        @NameInMap("DomainName")
        public String domainName;

        /**
         * <p>The contact information.</p>
         */
        @NameInMap("DomainSpecialBizContact")
        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact domainSpecialBizContact;

        /**
         * <p>The certificate information.</p>
         */
        @NameInMap("DomainSpecialBizCredentials")
        public java.util.List<QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizCredentials> domainSpecialBizCredentials;

        /**
         * <p>The order information.</p>
         */
        @NameInMap("DomainSpecialOrderResult")
        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult domainSpecialOrderResult;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-03-21 15:10:04.0</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-03-21 15:10:04.0</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The primary key.</p>
         * 
         * <strong>example:</strong>
         * <p>34083</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The order ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("OrderId")
        public String orderId;

        /**
         * <p>The product ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ProductId")
        public String productId;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>S20172315BJ37809</p>
         */
        @NameInMap("SaleId")
        public String saleId;

        /**
         * <p>The business status displayed on the frontend.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The description of the business status displayed on the frontend.</p>
         * 
         * <strong>example:</strong>
         * <p>Information verification succeeded</p>
         */
        @NameInMap("StatusDesc")
        public String statusDesc;

        /**
         * <p>The update time. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1605607875000</p>
         */
        @NameInMap("UpdateTime")
        public Long updateTime;

        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>121000000****</p>
         */
        @NameInMap("UserId")
        public String userId;

        public static QueryDomainSpecialBizDetailResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            QueryDomainSpecialBizDetailResponseBodyModule self = new QueryDomainSpecialBizDetailResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setAuditMsg(String auditMsg) {
            this.auditMsg = auditMsg;
            return this;
        }
        public String getAuditMsg() {
            return this.auditMsg;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setBizName(String bizName) {
            this.bizName = bizName;
            return this;
        }
        public String getBizName() {
            return this.bizName;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setBizNo(String bizNo) {
            this.bizNo = bizNo;
            return this;
        }
        public String getBizNo() {
            return this.bizNo;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setBizStatus(String bizStatus) {
            this.bizStatus = bizStatus;
            return this;
        }
        public String getBizStatus() {
            return this.bizStatus;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setBizType(String bizType) {
            this.bizType = bizType;
            return this;
        }
        public String getBizType() {
            return this.bizType;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setDomainName(String domainName) {
            this.domainName = domainName;
            return this;
        }
        public String getDomainName() {
            return this.domainName;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setDomainSpecialBizContact(QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact domainSpecialBizContact) {
            this.domainSpecialBizContact = domainSpecialBizContact;
            return this;
        }
        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizContact getDomainSpecialBizContact() {
            return this.domainSpecialBizContact;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setDomainSpecialBizCredentials(java.util.List<QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizCredentials> domainSpecialBizCredentials) {
            this.domainSpecialBizCredentials = domainSpecialBizCredentials;
            return this;
        }
        public java.util.List<QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialBizCredentials> getDomainSpecialBizCredentials() {
            return this.domainSpecialBizCredentials;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setDomainSpecialOrderResult(QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult domainSpecialOrderResult) {
            this.domainSpecialOrderResult = domainSpecialOrderResult;
            return this;
        }
        public QueryDomainSpecialBizDetailResponseBodyModuleDomainSpecialOrderResult getDomainSpecialOrderResult() {
            return this.domainSpecialOrderResult;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setOrderId(String orderId) {
            this.orderId = orderId;
            return this;
        }
        public String getOrderId() {
            return this.orderId;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setProductId(String productId) {
            this.productId = productId;
            return this;
        }
        public String getProductId() {
            return this.productId;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setSaleId(String saleId) {
            this.saleId = saleId;
            return this;
        }
        public String getSaleId() {
            return this.saleId;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setStatusDesc(String statusDesc) {
            this.statusDesc = statusDesc;
            return this;
        }
        public String getStatusDesc() {
            return this.statusDesc;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setUpdateTime(Long updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public Long getUpdateTime() {
            return this.updateTime;
        }

        public QueryDomainSpecialBizDetailResponseBodyModule setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

}
