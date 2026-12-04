// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListLivyServerResponseBody extends TeaModel {
    /**
     * <p>The list of Livy servers that meet the filter conditions.</p>
     */
    @NameInMap("data")
    public java.util.List<ListLivyServerResponseBodyData> data;

    /**
     * <p>The error code returned when the API request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Bad Request</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the API request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid request parameter.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the API request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>688003E1-D1B4-5468-957E-2FFB3AC8D79B</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListLivyServerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListLivyServerResponseBody self = new ListLivyServerResponseBody();
        return TeaModel.build(map, self);
    }

    public ListLivyServerResponseBody setData(java.util.List<ListLivyServerResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListLivyServerResponseBodyData> getData() {
        return this.data;
    }

    public ListLivyServerResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListLivyServerResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListLivyServerResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListLivyServerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListLivyServerResponseBodyData extends TeaModel {
        /**
         * <p>The JSON Web Token (JWT) used to access the Livy server. This field may be empty if the server has not generated a token. The example shows a fictitious token.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJleGFtcGxlIn0.example-signature</p>
         */
        @NameInMap("accessToken")
        public String accessToken;

        /**
         * <p>The identifier of the compute cluster that runs the Livy server. This field may be empty if the instance is not started.</p>
         * 
         * <strong>example:</strong>
         * <p>AT-120N</p>
         */
        @NameInMap("cluster")
        public String cluster;

        /**
         * <p>The configuration of the Livy server. The value is a JSON object string where both keys and values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;livy.server.spark.total.capacity&quot;:&quot;50&quot;}</p>
         */
        @NameInMap("config")
        public String config;

        /**
         * <p>The reason recorded when the Livy server fails to run.</p>
         * 
         * <strong>example:</strong>
         * <p>Livy server startup failed.</p>
         */
        @NameInMap("errorMsg")
        public String errorMsg;

        /**
         * <p>The time when the Livy server was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-26T03:08:56Z</p>
         */
        @NameInMap("gmtCreate")
        public String gmtCreate;

        /**
         * <p>The time when the Livy server was last updated.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-26T03:10:27Z</p>
         */
        @NameInMap("gmtModified")
        public String gmtModified;

        /**
         * <p>The ID of the MaxCompute instance that runs the Livy server. This field may be empty if the instance is not started.</p>
         * 
         * <strong>example:</strong>
         * <p>20261126030000000g001abcde</p>
         */
        @NameInMap("instId")
        public String instId;

        /**
         * <p>The name of the Livy server. The name is unique for each user.</p>
         * 
         * <strong>example:</strong>
         * <p>livy-demo</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The name of the MaxCompute project to which the Livy server belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>spark_demo_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>The name of the MaxCompute compute quota used by the Livy server.</p>
         * 
         * <strong>example:</strong>
         * <p>spark_demo_quota</p>
         */
        @NameInMap("quotaNickName")
        public String quotaNickName;

        /**
         * <p>The status of the Livy server. Valid values: Waiting, Starting, Running, Restarting, Terminating, Terminated, and Failed.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The ID of the MaxCompute tenant to which the Livy server belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>2000000000000000</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        /**
         * <p>The ID of the user to which the Livy server belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000000000</p>
         */
        @NameInMap("userId")
        public String userId;

        /**
         * <p>The account type of the user to which the Livy server belongs. A value of customer indicates an Alibaba Cloud account. A value of sub indicates a RAM user. A value of AssumedRoleUser indicates an STS temporary identity.</p>
         * 
         * <strong>example:</strong>
         * <p>customer</p>
         */
        @NameInMap("userType")
        public String userType;

        public static ListLivyServerResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListLivyServerResponseBodyData self = new ListLivyServerResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListLivyServerResponseBodyData setAccessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }
        public String getAccessToken() {
            return this.accessToken;
        }

        public ListLivyServerResponseBodyData setCluster(String cluster) {
            this.cluster = cluster;
            return this;
        }
        public String getCluster() {
            return this.cluster;
        }

        public ListLivyServerResponseBodyData setConfig(String config) {
            this.config = config;
            return this;
        }
        public String getConfig() {
            return this.config;
        }

        public ListLivyServerResponseBodyData setErrorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }
        public String getErrorMsg() {
            return this.errorMsg;
        }

        public ListLivyServerResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListLivyServerResponseBodyData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListLivyServerResponseBodyData setInstId(String instId) {
            this.instId = instId;
            return this;
        }
        public String getInstId() {
            return this.instId;
        }

        public ListLivyServerResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListLivyServerResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public ListLivyServerResponseBodyData setQuotaNickName(String quotaNickName) {
            this.quotaNickName = quotaNickName;
            return this;
        }
        public String getQuotaNickName() {
            return this.quotaNickName;
        }

        public ListLivyServerResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListLivyServerResponseBodyData setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public ListLivyServerResponseBodyData setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public ListLivyServerResponseBodyData setUserType(String userType) {
            this.userType = userType;
            return this;
        }
        public String getUserType() {
            return this.userType;
        }

    }

}
