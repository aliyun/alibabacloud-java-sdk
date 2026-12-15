// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class ListAppLoginMethodsResponseBody extends TeaModel {
    /**
     * <p>The access denial details returned by the gateway, typically a JSON string. This field is used only when authentication fails and the gateway provides details.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>Specifies whether retries are allowed for error responses. If true is returned, you can determine whether to retry based on the error message.</p>
     */
    @NameInMap("AllowRetry")
    public Boolean allowRetry;

    /**
     * <p>The application name returned in the response, which is used to locate the service that generated the response.</p>
     * 
     * <strong>example:</strong>
     * <p>msea-app-builder</p>
     */
    @NameInMap("AppName")
    public String appName;

    /**
     * <p>The dynamic error code returned in the response, which is used to supplement error diagnostics.</p>
     * 
     * <strong>example:</strong>
     * <p>INVALID_ARGUMENT</p>
     */
    @NameInMap("DynamicCode")
    public String dynamicCode;

    /**
     * <p>The dynamic error message returned in the response, which is used to supplement the error context.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid BizId parameter</p>
     */
    @NameInMap("DynamicMessage")
    public String dynamicMessage;

    /**
     * <p>The list of parameters for the error message. This field is returned only when the error response contains parameters.</p>
     */
    @NameInMap("ErrorArgs")
    public java.util.List<?> errorArgs;

    /**
     * <p>The reserved pagination field. The current implementation does not return results by page, so this field is typically not returned.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The list of currently valid logon methods and allowed registration types for the instance.</p>
     */
    @NameInMap("Module")
    public ListAppLoginMethodsResponseBodyModule module;

    /**
     * <p>The reserved pagination cursor field. The current implementation does not have subsequent pages, so this field is typically not returned.</p>
     * 
     * <strong>example:</strong>
     * <p>page-cursor-example-001</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the API request, which is used to associate request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>6C6B99AC-39EC-5350-874C-204128C905E6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The root cause error code returned in the response for issue troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>SYSTEM.ERROR</p>
     */
    @NameInMap("RootErrorCode")
    public String rootErrorCode;

    /**
     * <p>The root cause error description returned in the response for issue troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>System error</p>
     */
    @NameInMap("RootErrorMsg")
    public String rootErrorMsg;

    /**
     * <p>The synchronous execution flag in the common response. For the business processing result, see Module.</p>
     */
    @NameInMap("Synchro")
    public Boolean synchro;

    public static ListAppLoginMethodsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAppLoginMethodsResponseBody self = new ListAppLoginMethodsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAppLoginMethodsResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public ListAppLoginMethodsResponseBody setAllowRetry(Boolean allowRetry) {
        this.allowRetry = allowRetry;
        return this;
    }
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    public ListAppLoginMethodsResponseBody setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public ListAppLoginMethodsResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public ListAppLoginMethodsResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public ListAppLoginMethodsResponseBody setErrorArgs(java.util.List<?> errorArgs) {
        this.errorArgs = errorArgs;
        return this;
    }
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    public ListAppLoginMethodsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAppLoginMethodsResponseBody setModule(ListAppLoginMethodsResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public ListAppLoginMethodsResponseBodyModule getModule() {
        return this.module;
    }

    public ListAppLoginMethodsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAppLoginMethodsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAppLoginMethodsResponseBody setRootErrorCode(String rootErrorCode) {
        this.rootErrorCode = rootErrorCode;
        return this;
    }
    public String getRootErrorCode() {
        return this.rootErrorCode;
    }

    public ListAppLoginMethodsResponseBody setRootErrorMsg(String rootErrorMsg) {
        this.rootErrorMsg = rootErrorMsg;
        return this;
    }
    public String getRootErrorMsg() {
        return this.rootErrorMsg;
    }

    public ListAppLoginMethodsResponseBody setSynchro(Boolean synchro) {
        this.synchro = synchro;
        return this;
    }
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static class ListAppLoginMethodsResponseBodyModuleLoginMethods extends TeaModel {
        /**
         * <p>The time when the logon method was added, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-06T08:40:00Z</p>
         */
        @NameInMap("CreatedAt")
        public String createdAt;

        /**
         * <p>The application logon method ID, which can be passed to RemoveAppLoginMethod.</p>
         * 
         * <strong>example:</strong>
         * <p>45d2f3e5-e67c-4fa9-81b4-b475cb9e843e</p>
         */
        @NameInMap("LoginMethodId")
        public String loginMethodId;

        /**
         * <p>The masked logon identifier. For phone numbers, only the first three and last four digits are displayed.</p>
         * 
         * <strong>example:</strong>
         * <p>138****0000</p>
         */
        @NameInMap("MaskedIdentifier")
        public String maskedIdentifier;

        /**
         * <p>The logon method type. The initial version supports PHONE_OTP.</p>
         * 
         * <strong>example:</strong>
         * <p>PHONE_OTP</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListAppLoginMethodsResponseBodyModuleLoginMethods build(java.util.Map<String, ?> map) throws Exception {
            ListAppLoginMethodsResponseBodyModuleLoginMethods self = new ListAppLoginMethodsResponseBodyModuleLoginMethods();
            return TeaModel.build(map, self);
        }

        public ListAppLoginMethodsResponseBodyModuleLoginMethods setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListAppLoginMethodsResponseBodyModuleLoginMethods setLoginMethodId(String loginMethodId) {
            this.loginMethodId = loginMethodId;
            return this;
        }
        public String getLoginMethodId() {
            return this.loginMethodId;
        }

        public ListAppLoginMethodsResponseBodyModuleLoginMethods setMaskedIdentifier(String maskedIdentifier) {
            this.maskedIdentifier = maskedIdentifier;
            return this;
        }
        public String getMaskedIdentifier() {
            return this.maskedIdentifier;
        }

        public ListAppLoginMethodsResponseBodyModuleLoginMethods setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListAppLoginMethodsResponseBodyModule extends TeaModel {
        /**
         * <p>The list of valid logon methods. An empty array is returned if no methods are currently available.</p>
         */
        @NameInMap("LoginMethods")
        public java.util.List<ListAppLoginMethodsResponseBodyModuleLoginMethods> loginMethods;

        /**
         * <p>The registration types allowed for the instance. The formal logon mode supports PHONE_OTP.</p>
         */
        @NameInMap("SupportedTypes")
        public java.util.List<String> supportedTypes;

        public static ListAppLoginMethodsResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            ListAppLoginMethodsResponseBodyModule self = new ListAppLoginMethodsResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public ListAppLoginMethodsResponseBodyModule setLoginMethods(java.util.List<ListAppLoginMethodsResponseBodyModuleLoginMethods> loginMethods) {
            this.loginMethods = loginMethods;
            return this;
        }
        public java.util.List<ListAppLoginMethodsResponseBodyModuleLoginMethods> getLoginMethods() {
            return this.loginMethods;
        }

        public ListAppLoginMethodsResponseBodyModule setSupportedTypes(java.util.List<String> supportedTypes) {
            this.supportedTypes = supportedTypes;
            return this;
        }
        public java.util.List<String> getSupportedTypes() {
            return this.supportedTypes;
        }

    }

}
