// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetSparkSessionResponseBody extends TeaModel {
    /**
     * <p>The creation ticket and the retrieved Livy server and Spark session information.</p>
     */
    @NameInMap("data")
    public GetSparkSessionResponseBodyData data;

    /**
     * <p>The error code returned if the API request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Bad Request</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned if the API request fails.</p>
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

    public static GetSparkSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSparkSessionResponseBody self = new GetSparkSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSparkSessionResponseBody setData(GetSparkSessionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetSparkSessionResponseBodyData getData() {
        return this.data;
    }

    public GetSparkSessionResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetSparkSessionResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetSparkSessionResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetSparkSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetSparkSessionResponseBodyData extends TeaModel {
        /**
         * <p>The identifier of the computing cluster that runs the Livy server. This field may be empty if the instance has not been started.</p>
         * 
         * <strong>example:</strong>
         * <p>AT-120N</p>
         */
        @NameInMap("cluster")
        public String cluster;

        /**
         * <p>The reason recorded when the creation fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Livy server startup failed.</p>
         */
        @NameInMap("errorMsg")
        public String errorMsg;

        /**
         * <p>The time when the ticket was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-26T03:08:56Z</p>
         */
        @NameInMap("gmtCreate")
        public String gmtCreate;

        /**
         * <p>The time when the ticket was last updated.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-26T03:10:27Z</p>
         */
        @NameInMap("gmtModified")
        public String gmtModified;

        /**
         * <p>The JSON Web Token (JWT) used to access the Livy server. This field may be empty if the server has not generated a token. The example shows a fictitious token.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJleGFtcGxlIn0.example-signature</p>
         */
        @NameInMap("livyAccessToken")
        public String livyAccessToken;

        /**
         * <p>The Livy server configuration. The value is a JSON object string in which both the key and value of each item are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;livy.server.spark.total.capacity&quot;:&quot;50&quot;}</p>
         */
        @NameInMap("livyConfig")
        public String livyConfig;

        /**
         * <p>The ID of the MaxCompute instance that runs the Livy server. This field may be empty if the instance has not been started.</p>
         * 
         * <strong>example:</strong>
         * <p>20261126030000000g001abcde</p>
         */
        @NameInMap("livyInstId")
        public String livyInstId;

        /**
         * <p>The name of the associated Livy server.</p>
         * 
         * <strong>example:</strong>
         * <p>livy-demo</p>
         */
        @NameInMap("livyName")
        public String livyName;

        /**
         * <p>The name of the MaxCompute computing quota used by the Livy server.</p>
         * 
         * <strong>example:</strong>
         * <p>spark_demo_quota</p>
         */
        @NameInMap("livyQuotaNickName")
        public String livyQuotaNickName;

        /**
         * <p>The status of the associated Livy server. Valid values:</p>
         * <ul>
         * <li>Waiting: Waiting to start.</li>
         * <li>Starting: Starting.</li>
         * <li>Running: Running.</li>
         * <li>Restarting: Restarting.</li>
         * <li>Terminating: Terminating.</li>
         * <li>Terminated: Terminated.</li>
         * <li>Failed: Failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("livyStatus")
        public String livyStatus;

        /**
         * <p>The name of the MaxCompute project to which the Livy server belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>spark_demo_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>The Spark session configuration retrieved from Livy, returned as a JSON object string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;spark.executor.instances&quot;:&quot;2&quot;}</p>
         */
        @NameInMap("sparkConfig")
        public String sparkConfig;

        /**
         * <p>The identifier of the Spark session in the associated Livy server. This field may be empty if the session has not been created.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("sparkId")
        public String sparkId;

        /**
         * <p>The type of the Spark session retrieved from Livy.</p>
         * 
         * <strong>example:</strong>
         * <p>pyspark</p>
         */
        @NameInMap("sparkKind")
        public String sparkKind;

        /**
         * <p>The running status of the Spark session retrieved from Livy. A value of idle indicates that the session is ready and idle.</p>
         * 
         * <strong>example:</strong>
         * <p>idle</p>
         */
        @NameInMap("sparkState")
        public String sparkState;

        /**
         * <p>The asynchronous creation status. Valid values:</p>
         * <ul>
         * <li>pending: The creation is in progress.</li>
         * <li>created: The creation is complete.</li>
         * <li>failed: The creation failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>created</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The ID of the MaxCompute tenant that submitted the creation request.</p>
         * 
         * <strong>example:</strong>
         * <p>2000000000000000</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        /**
         * <p>The ticket ID of the creation request.</p>
         * 
         * <strong>example:</strong>
         * <p>3f82546c-fc23-49cb-97b9-001d69cc5218</p>
         */
        @NameInMap("ticketId")
        public String ticketId;

        /**
         * <p>The ID of the user that submitted the creation request.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000000000</p>
         */
        @NameInMap("userId")
        public String userId;

        /**
         * <p>The account type of the user to which the Livy server belongs. Valid values:</p>
         * <ul>
         * <li>customer: Alibaba Cloud account.</li>
         * <li>sub: RAM user.</li>
         * <li>AssumedRoleUser: STS temporary identity.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>customer</p>
         */
        @NameInMap("userType")
        public String userType;

        public static GetSparkSessionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetSparkSessionResponseBodyData self = new GetSparkSessionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetSparkSessionResponseBodyData setCluster(String cluster) {
            this.cluster = cluster;
            return this;
        }
        public String getCluster() {
            return this.cluster;
        }

        public GetSparkSessionResponseBodyData setErrorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }
        public String getErrorMsg() {
            return this.errorMsg;
        }

        public GetSparkSessionResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetSparkSessionResponseBodyData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetSparkSessionResponseBodyData setLivyAccessToken(String livyAccessToken) {
            this.livyAccessToken = livyAccessToken;
            return this;
        }
        public String getLivyAccessToken() {
            return this.livyAccessToken;
        }

        public GetSparkSessionResponseBodyData setLivyConfig(String livyConfig) {
            this.livyConfig = livyConfig;
            return this;
        }
        public String getLivyConfig() {
            return this.livyConfig;
        }

        public GetSparkSessionResponseBodyData setLivyInstId(String livyInstId) {
            this.livyInstId = livyInstId;
            return this;
        }
        public String getLivyInstId() {
            return this.livyInstId;
        }

        public GetSparkSessionResponseBodyData setLivyName(String livyName) {
            this.livyName = livyName;
            return this;
        }
        public String getLivyName() {
            return this.livyName;
        }

        public GetSparkSessionResponseBodyData setLivyQuotaNickName(String livyQuotaNickName) {
            this.livyQuotaNickName = livyQuotaNickName;
            return this;
        }
        public String getLivyQuotaNickName() {
            return this.livyQuotaNickName;
        }

        public GetSparkSessionResponseBodyData setLivyStatus(String livyStatus) {
            this.livyStatus = livyStatus;
            return this;
        }
        public String getLivyStatus() {
            return this.livyStatus;
        }

        public GetSparkSessionResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetSparkSessionResponseBodyData setSparkConfig(String sparkConfig) {
            this.sparkConfig = sparkConfig;
            return this;
        }
        public String getSparkConfig() {
            return this.sparkConfig;
        }

        public GetSparkSessionResponseBodyData setSparkId(String sparkId) {
            this.sparkId = sparkId;
            return this;
        }
        public String getSparkId() {
            return this.sparkId;
        }

        public GetSparkSessionResponseBodyData setSparkKind(String sparkKind) {
            this.sparkKind = sparkKind;
            return this;
        }
        public String getSparkKind() {
            return this.sparkKind;
        }

        public GetSparkSessionResponseBodyData setSparkState(String sparkState) {
            this.sparkState = sparkState;
            return this;
        }
        public String getSparkState() {
            return this.sparkState;
        }

        public GetSparkSessionResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetSparkSessionResponseBodyData setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public GetSparkSessionResponseBodyData setTicketId(String ticketId) {
            this.ticketId = ticketId;
            return this;
        }
        public String getTicketId() {
            return this.ticketId;
        }

        public GetSparkSessionResponseBodyData setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public GetSparkSessionResponseBodyData setUserType(String userType) {
            this.userType = userType;
            return this;
        }
        public String getUserType() {
            return this.userType;
        }

    }

}
