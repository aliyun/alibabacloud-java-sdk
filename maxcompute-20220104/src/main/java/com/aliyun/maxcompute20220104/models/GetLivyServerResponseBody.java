// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetLivyServerResponseBody extends TeaModel {
    /**
     * <p>The running status and configuration of the specified Livy server.</p>
     */
    @NameInMap("data")
    public GetLivyServerResponseBodyData data;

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

    public static GetLivyServerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLivyServerResponseBody self = new GetLivyServerResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLivyServerResponseBody setData(GetLivyServerResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetLivyServerResponseBodyData getData() {
        return this.data;
    }

    public GetLivyServerResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetLivyServerResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetLivyServerResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetLivyServerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetLivyServerResponseBodyData extends TeaModel {
        /**
         * <p>The JWT used to access the Livy server. This value may be empty if the server has not generated a token. The example is a fictitious token.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJleGFtcGxlIn0.example-signature</p>
         */
        @NameInMap("accessToken")
        public String accessToken;

        /**
         * <p>The identifier of the computing cluster that runs the Livy server. This value may be empty if the instance has not been started.</p>
         * 
         * <strong>example:</strong>
         * <p>AT-120N</p>
         */
        @NameInMap("cluster")
        public String cluster;

        /**
         * <p>The configuration of the Livy server. The value is a JSON object string, where the key and value of each item are strings.</p>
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
         * <p>The ID of the MaxCompute instance that runs the Livy server. This value may be empty if the instance has not been started.</p>
         * 
         * <strong>example:</strong>
         * <p>20261126030000000g001abcde</p>
         */
        @NameInMap("instId")
        public String instId;

        /**
         * <p>The name of the Livy server. The name is unique within the same user.</p>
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
         * <p>The name of the MaxCompute computing quota used by the Livy server.</p>
         * 
         * <strong>example:</strong>
         * <p>spark_demo_quota</p>
         */
        @NameInMap("quotaNickName")
        public String quotaNickName;

        /**
         * <p>The status of the Livy server. Valid values: Waiting (waiting to start), Starting (starting), Running (running), Restarting (restarting), Terminating (stopping), Terminated (stopped), and Failed (failed).</p>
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
         * <p>The account type of the user to which the Livy server belongs. A value of customer indicates an Alibaba Cloud account, sub indicates a RAM user, and AssumedRoleUser indicates an STS temporary identity.</p>
         * 
         * <strong>example:</strong>
         * <p>customer</p>
         */
        @NameInMap("userType")
        public String userType;

        public static GetLivyServerResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetLivyServerResponseBodyData self = new GetLivyServerResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetLivyServerResponseBodyData setAccessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }
        public String getAccessToken() {
            return this.accessToken;
        }

        public GetLivyServerResponseBodyData setCluster(String cluster) {
            this.cluster = cluster;
            return this;
        }
        public String getCluster() {
            return this.cluster;
        }

        public GetLivyServerResponseBodyData setConfig(String config) {
            this.config = config;
            return this;
        }
        public String getConfig() {
            return this.config;
        }

        public GetLivyServerResponseBodyData setErrorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }
        public String getErrorMsg() {
            return this.errorMsg;
        }

        public GetLivyServerResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetLivyServerResponseBodyData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetLivyServerResponseBodyData setInstId(String instId) {
            this.instId = instId;
            return this;
        }
        public String getInstId() {
            return this.instId;
        }

        public GetLivyServerResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetLivyServerResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetLivyServerResponseBodyData setQuotaNickName(String quotaNickName) {
            this.quotaNickName = quotaNickName;
            return this;
        }
        public String getQuotaNickName() {
            return this.quotaNickName;
        }

        public GetLivyServerResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetLivyServerResponseBodyData setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public GetLivyServerResponseBodyData setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public GetLivyServerResponseBodyData setUserType(String userType) {
            this.userType = userType;
            return this;
        }
        public String getUserType() {
            return this.userType;
        }

    }

}
