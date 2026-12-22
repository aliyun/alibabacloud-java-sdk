// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListAuthorizedDataServiceApiDetailsResponseBody extends TeaModel {
    /**
     * <p>The error code. OK indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid parameter</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The query result.</p>
     */
    @NameInMap("Result")
    public ListAuthorizedDataServiceApiDetailsResponseBodyResult result;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListAuthorizedDataServiceApiDetailsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAuthorizedDataServiceApiDetailsResponseBody self = new ListAuthorizedDataServiceApiDetailsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAuthorizedDataServiceApiDetailsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListAuthorizedDataServiceApiDetailsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListAuthorizedDataServiceApiDetailsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListAuthorizedDataServiceApiDetailsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAuthorizedDataServiceApiDetailsResponseBody setResult(ListAuthorizedDataServiceApiDetailsResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public ListAuthorizedDataServiceApiDetailsResponseBodyResult getResult() {
        return this.result;
    }

    public ListAuthorizedDataServiceApiDetailsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedDevReturnParameters extends TeaModel {
        /**
         * <p>The example value.</p>
         * 
         * <strong>example:</strong>
         * <p>example1</p>
         */
        @NameInMap("ExampleValue")
        public String exampleValue;

        /**
         * <p>The authorization status of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("IsAuthorized")
        public Integer isAuthorized;

        /**
         * <p>The data type of the parameter. Valid values:</p>
         * <ul>
         * <li>3: Long integer.</li>
         * <li>0: String.</li>
         * <li>4: Single-precision floating-point number.</li>
         * <li>11: Array.</li>
         * <li>8: Binary data.</li>
         * <li>2: Short integer.</li>
         * <li>10: Date and time in the yyyy-MM-dd HH:mm:ss format.</li>
         * <li>1: Integer.</li>
         * <li>12: Integer array.</li>
         * <li>9: High-precision decimal number.</li>
         * <li>6: Byte.</li>
         * <li>5: Double-precision floating-point number.</li>
         * <li>13: String array.</li>
         * <li>7: Boolean.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ParameterDataType")
        public Integer parameterDataType;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>description1</p>
         */
        @NameInMap("ParameterDescription")
        public String parameterDescription;

        /**
         * <p>The name of the parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>param1</p>
         */
        @NameInMap("ParameterName")
        public String parameterName;

        public static ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedDevReturnParameters build(java.util.Map<String, ?> map) throws Exception {
            ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedDevReturnParameters self = new ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedDevReturnParameters();
            return TeaModel.build(map, self);
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedDevReturnParameters setExampleValue(String exampleValue) {
            this.exampleValue = exampleValue;
            return this;
        }
        public String getExampleValue() {
            return this.exampleValue;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedDevReturnParameters setIsAuthorized(Integer isAuthorized) {
            this.isAuthorized = isAuthorized;
            return this;
        }
        public Integer getIsAuthorized() {
            return this.isAuthorized;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedDevReturnParameters setParameterDataType(Integer parameterDataType) {
            this.parameterDataType = parameterDataType;
            return this;
        }
        public Integer getParameterDataType() {
            return this.parameterDataType;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedDevReturnParameters setParameterDescription(String parameterDescription) {
            this.parameterDescription = parameterDescription;
            return this;
        }
        public String getParameterDescription() {
            return this.parameterDescription;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedDevReturnParameters setParameterName(String parameterName) {
            this.parameterName = parameterName;
            return this;
        }
        public String getParameterName() {
            return this.parameterName;
        }

    }

    public static class ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedProdReturnParameters extends TeaModel {
        /**
         * <p>The example value.</p>
         * 
         * <strong>example:</strong>
         * <p>example1</p>
         */
        @NameInMap("ExampleValue")
        public String exampleValue;

        /**
         * <p>The authorization status of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("IsAuthorized")
        public Integer isAuthorized;

        /**
         * <p>The data type of the parameter. Valid values:</p>
         * <ul>
         * <li>3: Long integer.</li>
         * <li>0: String.</li>
         * <li>4: Single-precision floating-point number.</li>
         * <li>11: Array.</li>
         * <li>8: Binary data.</li>
         * <li>2: Short integer.</li>
         * <li>10: Date and time in the yyyy-MM-dd HH:mm:ss format.</li>
         * <li>1: Integer.</li>
         * <li>12: Integer array.</li>
         * <li>9: High-precision decimal number.</li>
         * <li>6: Byte.</li>
         * <li>5: Double-precision floating-point number.</li>
         * <li>13: String array.</li>
         * <li>7: Boolean.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ParameterDataType")
        public Integer parameterDataType;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>description1</p>
         */
        @NameInMap("ParameterDescription")
        public String parameterDescription;

        /**
         * <p>The name of the parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>param1</p>
         */
        @NameInMap("ParameterName")
        public String parameterName;

        public static ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedProdReturnParameters build(java.util.Map<String, ?> map) throws Exception {
            ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedProdReturnParameters self = new ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedProdReturnParameters();
            return TeaModel.build(map, self);
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedProdReturnParameters setExampleValue(String exampleValue) {
            this.exampleValue = exampleValue;
            return this;
        }
        public String getExampleValue() {
            return this.exampleValue;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedProdReturnParameters setIsAuthorized(Integer isAuthorized) {
            this.isAuthorized = isAuthorized;
            return this;
        }
        public Integer getIsAuthorized() {
            return this.isAuthorized;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedProdReturnParameters setParameterDataType(Integer parameterDataType) {
            this.parameterDataType = parameterDataType;
            return this;
        }
        public Integer getParameterDataType() {
            return this.parameterDataType;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedProdReturnParameters setParameterDescription(String parameterDescription) {
            this.parameterDescription = parameterDescription;
            return this;
        }
        public String getParameterDescription() {
            return this.parameterDescription;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedProdReturnParameters setParameterName(String parameterName) {
            this.parameterName = parameterName;
            return this;
        }
        public String getParameterName() {
            return this.parameterName;
        }

    }

    public static class ListAuthorizedDataServiceApiDetailsResponseBodyResultData extends TeaModel {
        /**
         * <p>API_ID</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("ApiId")
        public Long apiId;

        /**
         * <p>The name of the API.</p>
         * 
         * <strong>example:</strong>
         * <p>GetData</p>
         */
        @NameInMap("ApiName")
        public String apiName;

        /**
         * <p>The ID of the application.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("AppId")
        public Long appId;

        /**
         * <p>The permission type.</p>
         * 
         * <strong>example:</strong>
         * <p>Usage permission</p>
         */
        @NameInMap("AuthType")
        public String authType;

        /**
         * <p>The list of authorized fields for the API in the development environment.</p>
         */
        @NameInMap("AuthorizedDevReturnParameters")
        public java.util.List<ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedDevReturnParameters> authorizedDevReturnParameters;

        /**
         * <p>The list of authorized fields for the API in the production environment.</p>
         */
        @NameInMap("AuthorizedProdReturnParameters")
        public java.util.List<ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedProdReturnParameters> authorizedProdReturnParameters;

        /**
         * <p>The description of the API.</p>
         * 
         * <strong>example:</strong>
         * <p>Description1</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The validity period of API permissions in the development environment.</p>
         * 
         * <strong>example:</strong>
         * <p>2035-12-31</p>
         */
        @NameInMap("DevAuthPeriod")
        public String devAuthPeriod;

        /**
         * <p>The validity period of API permissions in the production environment.</p>
         * 
         * <strong>example:</strong>
         * <p>2035-12-31</p>
         */
        @NameInMap("ProdAuthPeriod")
        public String prodAuthPeriod;

        /**
         * <p>The ID of the data service project.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        public static ListAuthorizedDataServiceApiDetailsResponseBodyResultData build(java.util.Map<String, ?> map) throws Exception {
            ListAuthorizedDataServiceApiDetailsResponseBodyResultData self = new ListAuthorizedDataServiceApiDetailsResponseBodyResultData();
            return TeaModel.build(map, self);
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultData setApiId(Long apiId) {
            this.apiId = apiId;
            return this;
        }
        public Long getApiId() {
            return this.apiId;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultData setApiName(String apiName) {
            this.apiName = apiName;
            return this;
        }
        public String getApiName() {
            return this.apiName;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultData setAppId(Long appId) {
            this.appId = appId;
            return this;
        }
        public Long getAppId() {
            return this.appId;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultData setAuthType(String authType) {
            this.authType = authType;
            return this;
        }
        public String getAuthType() {
            return this.authType;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultData setAuthorizedDevReturnParameters(java.util.List<ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedDevReturnParameters> authorizedDevReturnParameters) {
            this.authorizedDevReturnParameters = authorizedDevReturnParameters;
            return this;
        }
        public java.util.List<ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedDevReturnParameters> getAuthorizedDevReturnParameters() {
            return this.authorizedDevReturnParameters;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultData setAuthorizedProdReturnParameters(java.util.List<ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedProdReturnParameters> authorizedProdReturnParameters) {
            this.authorizedProdReturnParameters = authorizedProdReturnParameters;
            return this;
        }
        public java.util.List<ListAuthorizedDataServiceApiDetailsResponseBodyResultDataAuthorizedProdReturnParameters> getAuthorizedProdReturnParameters() {
            return this.authorizedProdReturnParameters;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultData setDevAuthPeriod(String devAuthPeriod) {
            this.devAuthPeriod = devAuthPeriod;
            return this;
        }
        public String getDevAuthPeriod() {
            return this.devAuthPeriod;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultData setProdAuthPeriod(String prodAuthPeriod) {
            this.prodAuthPeriod = prodAuthPeriod;
            return this;
        }
        public String getProdAuthPeriod() {
            return this.prodAuthPeriod;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResultData setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

    }

    public static class ListAuthorizedDataServiceApiDetailsResponseBodyResult extends TeaModel {
        /**
         * <p>The list of authorized API details.</p>
         */
        @NameInMap("Data")
        public java.util.List<ListAuthorizedDataServiceApiDetailsResponseBodyResultData> data;

        /**
         * <p>The total count.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("TotalCount")
        public Long totalCount;

        public static ListAuthorizedDataServiceApiDetailsResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            ListAuthorizedDataServiceApiDetailsResponseBodyResult self = new ListAuthorizedDataServiceApiDetailsResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResult setData(java.util.List<ListAuthorizedDataServiceApiDetailsResponseBodyResultData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<ListAuthorizedDataServiceApiDetailsResponseBodyResultData> getData() {
            return this.data;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBodyResult setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
