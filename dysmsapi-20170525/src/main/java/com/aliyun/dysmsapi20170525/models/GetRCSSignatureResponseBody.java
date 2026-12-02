// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class GetRCSSignatureResponseBody extends TeaModel {
    /**
     * <p>The details returned when access is denied.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The request status code. OK indicates that the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public GetRCSSignatureResponseBodyData data;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A90E4451-FED7-49D2-87C8-00700A8C4D0D</p>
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
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetRCSSignatureResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetRCSSignatureResponseBody self = new GetRCSSignatureResponseBody();
        return TeaModel.build(map, self);
    }

    public GetRCSSignatureResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetRCSSignatureResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetRCSSignatureResponseBody setData(GetRCSSignatureResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetRCSSignatureResponseBodyData getData() {
        return this.data;
    }

    public GetRCSSignatureResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetRCSSignatureResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetRCSSignatureResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetRCSSignatureResponseBodyDataRegisterResultListRegisterStatusReasons extends TeaModel {
        /**
         * <p>The reason code of the registration status.</p>
         * 
         * <strong>example:</strong>
         * <p>1001</p>
         */
        @NameInMap("ReasonCode")
        public String reasonCode;

        /**
         * <p>The list of reason descriptions.</p>
         */
        @NameInMap("ReasonDescList")
        public java.util.List<String> reasonDescList;

        public static GetRCSSignatureResponseBodyDataRegisterResultListRegisterStatusReasons build(java.util.Map<String, ?> map) throws Exception {
            GetRCSSignatureResponseBodyDataRegisterResultListRegisterStatusReasons self = new GetRCSSignatureResponseBodyDataRegisterResultListRegisterStatusReasons();
            return TeaModel.build(map, self);
        }

        public GetRCSSignatureResponseBodyDataRegisterResultListRegisterStatusReasons setReasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }
        public String getReasonCode() {
            return this.reasonCode;
        }

        public GetRCSSignatureResponseBodyDataRegisterResultListRegisterStatusReasons setReasonDescList(java.util.List<String> reasonDescList) {
            this.reasonDescList = reasonDescList;
            return this;
        }
        public java.util.List<String> getReasonDescList() {
            return this.reasonDescList;
        }

    }

    public static class GetRCSSignatureResponseBodyDataRegisterResultList extends TeaModel {
        /**
         * <p>The carrier code.</p>
         * 
         * <strong>example:</strong>
         * <p>mobile</p>
         */
        @NameInMap("OperatorCode")
        public String operatorCode;

        /**
         * <p>The product type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ProductType")
        public Long productType;

        /**
         * <p>The time when the registration was completed, in the format of YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-01 00:00:00</p>
         */
        @NameInMap("RegisterCompleteTime")
        public String registerCompleteTime;

        /**
         * <p>The registration status. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Registration in progress.</li>
         * <li><strong>2</strong>: Registration failed.</li>
         * <li><strong>3</strong>: Registration succeeded.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RegisterStatus")
        public Long registerStatus;

        /**
         * <p>The list of registration status reasons.</p>
         */
        @NameInMap("RegisterStatusReasons")
        public java.util.List<GetRCSSignatureResponseBodyDataRegisterResultListRegisterStatusReasons> registerStatusReasons;

        public static GetRCSSignatureResponseBodyDataRegisterResultList build(java.util.Map<String, ?> map) throws Exception {
            GetRCSSignatureResponseBodyDataRegisterResultList self = new GetRCSSignatureResponseBodyDataRegisterResultList();
            return TeaModel.build(map, self);
        }

        public GetRCSSignatureResponseBodyDataRegisterResultList setOperatorCode(String operatorCode) {
            this.operatorCode = operatorCode;
            return this;
        }
        public String getOperatorCode() {
            return this.operatorCode;
        }

        public GetRCSSignatureResponseBodyDataRegisterResultList setProductType(Long productType) {
            this.productType = productType;
            return this;
        }
        public Long getProductType() {
            return this.productType;
        }

        public GetRCSSignatureResponseBodyDataRegisterResultList setRegisterCompleteTime(String registerCompleteTime) {
            this.registerCompleteTime = registerCompleteTime;
            return this;
        }
        public String getRegisterCompleteTime() {
            return this.registerCompleteTime;
        }

        public GetRCSSignatureResponseBodyDataRegisterResultList setRegisterStatus(Long registerStatus) {
            this.registerStatus = registerStatus;
            return this;
        }
        public Long getRegisterStatus() {
            return this.registerStatus;
        }

        public GetRCSSignatureResponseBodyDataRegisterResultList setRegisterStatusReasons(java.util.List<GetRCSSignatureResponseBodyDataRegisterResultListRegisterStatusReasons> registerStatusReasons) {
            this.registerStatusReasons = registerStatusReasons;
            return this;
        }
        public java.util.List<GetRCSSignatureResponseBodyDataRegisterResultListRegisterStatusReasons> getRegisterStatusReasons() {
            return this.registerStatusReasons;
        }

    }

    public static class GetRCSSignatureResponseBodyDataShelfResultListShelfStatusReasons extends TeaModel {
        /**
         * <p>The reason code of the listing status.</p>
         * 
         * <strong>example:</strong>
         * <p>1001</p>
         */
        @NameInMap("ReasonCode")
        public String reasonCode;

        /**
         * <p>The list of reason descriptions.</p>
         */
        @NameInMap("ReasonDescList")
        public java.util.List<String> reasonDescList;

        public static GetRCSSignatureResponseBodyDataShelfResultListShelfStatusReasons build(java.util.Map<String, ?> map) throws Exception {
            GetRCSSignatureResponseBodyDataShelfResultListShelfStatusReasons self = new GetRCSSignatureResponseBodyDataShelfResultListShelfStatusReasons();
            return TeaModel.build(map, self);
        }

        public GetRCSSignatureResponseBodyDataShelfResultListShelfStatusReasons setReasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }
        public String getReasonCode() {
            return this.reasonCode;
        }

        public GetRCSSignatureResponseBodyDataShelfResultListShelfStatusReasons setReasonDescList(java.util.List<String> reasonDescList) {
            this.reasonDescList = reasonDescList;
            return this;
        }
        public java.util.List<String> getReasonDescList() {
            return this.reasonDescList;
        }

    }

    public static class GetRCSSignatureResponseBodyDataShelfResultList extends TeaModel {
        /**
         * <p>The carrier code.</p>
         * 
         * <strong>example:</strong>
         * <p>mobile</p>
         */
        @NameInMap("OperatorCode")
        public String operatorCode;

        /**
         * <p>The product type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ProductType")
        public Long productType;

        /**
         * <p>The listing status. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Listing in progress.</li>
         * <li><strong>2</strong>: Listing succeeded.</li>
         * <li><strong>3</strong>: Listing failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("ShelfStatus")
        public Long shelfStatus;

        /**
         * <p>The list of listing status reasons.</p>
         */
        @NameInMap("ShelfStatusReasons")
        public java.util.List<GetRCSSignatureResponseBodyDataShelfResultListShelfStatusReasons> shelfStatusReasons;

        public static GetRCSSignatureResponseBodyDataShelfResultList build(java.util.Map<String, ?> map) throws Exception {
            GetRCSSignatureResponseBodyDataShelfResultList self = new GetRCSSignatureResponseBodyDataShelfResultList();
            return TeaModel.build(map, self);
        }

        public GetRCSSignatureResponseBodyDataShelfResultList setOperatorCode(String operatorCode) {
            this.operatorCode = operatorCode;
            return this;
        }
        public String getOperatorCode() {
            return this.operatorCode;
        }

        public GetRCSSignatureResponseBodyDataShelfResultList setProductType(Long productType) {
            this.productType = productType;
            return this;
        }
        public Long getProductType() {
            return this.productType;
        }

        public GetRCSSignatureResponseBodyDataShelfResultList setShelfStatus(Long shelfStatus) {
            this.shelfStatus = shelfStatus;
            return this;
        }
        public Long getShelfStatus() {
            return this.shelfStatus;
        }

        public GetRCSSignatureResponseBodyDataShelfResultList setShelfStatusReasons(java.util.List<GetRCSSignatureResponseBodyDataShelfResultListShelfStatusReasons> shelfStatusReasons) {
            this.shelfStatusReasons = shelfStatusReasons;
            return this;
        }
        public java.util.List<GetRCSSignatureResponseBodyDataShelfResultListShelfStatusReasons> getShelfStatusReasons() {
            return this.shelfStatusReasons;
        }

    }

    public static class GetRCSSignatureResponseBodyData extends TeaModel {
        /**
         * <p>The industry type code.</p>
         * 
         * <strong>example:</strong>
         * <p>9</p>
         */
        @NameInMap("Category")
        public Long category;

        /**
         * <p>The unique identifier of the Chatbot.</p>
         * 
         * <strong>example:</strong>
         * <p>RCS_CHATBOT_123410123</p>
         */
        @NameInMap("ChatbotCode")
        public String chatbotCode;

        /**
         * <p>The name of the Chatbot.</p>
         * 
         * <strong>example:</strong>
         * <p>Chinese name example</p>
         */
        @NameInMap("ChatbotName")
        public String chatbotName;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>Aliyun official Chatbot</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The latitude of the address. The value is in numeric format with up to 3 decimal places.</p>
         * 
         * <strong>example:</strong>
         * <p>30.000</p>
         */
        @NameInMap("Latitude")
        public String latitude;

        /**
         * <p>The fileKey of the logo image.</p>
         */
        @NameInMap("Logo")
        public String logo;

        /**
         * <p>The longitude of the address. The value is in numeric format with up to 3 decimal places.</p>
         * 
         * <strong>example:</strong>
         * <p>120.000</p>
         */
        @NameInMap("Longitude")
        public String longitude;

        /**
         * <p>The office address.</p>
         * 
         * <strong>example:</strong>
         * <p>No.XX, XX Road, Xihu District, Hangzhou</p>
         */
        @NameInMap("OfficeAddress")
        public String officeAddress;

        /**
         * <p>The list of registration results.</p>
         */
        @NameInMap("RegisterResultList")
        public java.util.List<GetRCSSignatureResponseBodyDataRegisterResultList> registerResultList;

        /**
         * <p>The service email address.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:service@example.com">service@example.com</a></p>
         */
        @NameInMap("ServiceEmail")
        public String serviceEmail;

        /**
         * <p>The service phone number.</p>
         * 
         * <strong>example:</strong>
         * <p>400-800-****</p>
         */
        @NameInMap("ServicePhone")
        public String servicePhone;

        /**
         * <p>The URL of the terms of service.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://www.example.com/terms">https://www.example.com/terms</a></p>
         */
        @NameInMap("ServiceTerms")
        public String serviceTerms;

        /**
         * <p>The URL of the official service website.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://www.example.com">https://www.example.com</a></p>
         */
        @NameInMap("ServiceWebsite")
        public String serviceWebsite;

        /**
         * <p>The list of listing results.</p>
         */
        @NameInMap("ShelfResultList")
        public java.util.List<GetRCSSignatureResponseBodyDataShelfResultList> shelfResultList;

        /**
         * <p>The unique identifier of the signature.</p>
         * 
         * <strong>example:</strong>
         * <p>100000</p>
         */
        @NameInMap("SignId")
        public Long signId;

        /**
         * <p>The signature name.</p>
         * 
         * <strong>example:</strong>
         * <p>Chinese name example</p>
         */
        @NameInMap("SignName")
        public String signName;

        public static GetRCSSignatureResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetRCSSignatureResponseBodyData self = new GetRCSSignatureResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetRCSSignatureResponseBodyData setCategory(Long category) {
            this.category = category;
            return this;
        }
        public Long getCategory() {
            return this.category;
        }

        public GetRCSSignatureResponseBodyData setChatbotCode(String chatbotCode) {
            this.chatbotCode = chatbotCode;
            return this;
        }
        public String getChatbotCode() {
            return this.chatbotCode;
        }

        public GetRCSSignatureResponseBodyData setChatbotName(String chatbotName) {
            this.chatbotName = chatbotName;
            return this;
        }
        public String getChatbotName() {
            return this.chatbotName;
        }

        public GetRCSSignatureResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetRCSSignatureResponseBodyData setLatitude(String latitude) {
            this.latitude = latitude;
            return this;
        }
        public String getLatitude() {
            return this.latitude;
        }

        public GetRCSSignatureResponseBodyData setLogo(String logo) {
            this.logo = logo;
            return this;
        }
        public String getLogo() {
            return this.logo;
        }

        public GetRCSSignatureResponseBodyData setLongitude(String longitude) {
            this.longitude = longitude;
            return this;
        }
        public String getLongitude() {
            return this.longitude;
        }

        public GetRCSSignatureResponseBodyData setOfficeAddress(String officeAddress) {
            this.officeAddress = officeAddress;
            return this;
        }
        public String getOfficeAddress() {
            return this.officeAddress;
        }

        public GetRCSSignatureResponseBodyData setRegisterResultList(java.util.List<GetRCSSignatureResponseBodyDataRegisterResultList> registerResultList) {
            this.registerResultList = registerResultList;
            return this;
        }
        public java.util.List<GetRCSSignatureResponseBodyDataRegisterResultList> getRegisterResultList() {
            return this.registerResultList;
        }

        public GetRCSSignatureResponseBodyData setServiceEmail(String serviceEmail) {
            this.serviceEmail = serviceEmail;
            return this;
        }
        public String getServiceEmail() {
            return this.serviceEmail;
        }

        public GetRCSSignatureResponseBodyData setServicePhone(String servicePhone) {
            this.servicePhone = servicePhone;
            return this;
        }
        public String getServicePhone() {
            return this.servicePhone;
        }

        public GetRCSSignatureResponseBodyData setServiceTerms(String serviceTerms) {
            this.serviceTerms = serviceTerms;
            return this;
        }
        public String getServiceTerms() {
            return this.serviceTerms;
        }

        public GetRCSSignatureResponseBodyData setServiceWebsite(String serviceWebsite) {
            this.serviceWebsite = serviceWebsite;
            return this;
        }
        public String getServiceWebsite() {
            return this.serviceWebsite;
        }

        public GetRCSSignatureResponseBodyData setShelfResultList(java.util.List<GetRCSSignatureResponseBodyDataShelfResultList> shelfResultList) {
            this.shelfResultList = shelfResultList;
            return this;
        }
        public java.util.List<GetRCSSignatureResponseBodyDataShelfResultList> getShelfResultList() {
            return this.shelfResultList;
        }

        public GetRCSSignatureResponseBodyData setSignId(Long signId) {
            this.signId = signId;
            return this;
        }
        public Long getSignId() {
            return this.signId;
        }

        public GetRCSSignatureResponseBodyData setSignName(String signName) {
            this.signName = signName;
            return this;
        }
        public String getSignName() {
            return this.signName;
        }

    }

}
