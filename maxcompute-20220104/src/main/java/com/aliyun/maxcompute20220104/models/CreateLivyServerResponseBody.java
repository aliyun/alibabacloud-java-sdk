// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateLivyServerResponseBody extends TeaModel {
    /**
     * <p>The information about the Livy server submitted for creation.</p>
     */
    @NameInMap("data")
    public CreateLivyServerResponseBodyData data;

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

    public static CreateLivyServerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateLivyServerResponseBody self = new CreateLivyServerResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateLivyServerResponseBody setData(CreateLivyServerResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateLivyServerResponseBodyData getData() {
        return this.data;
    }

    public CreateLivyServerResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public CreateLivyServerResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public CreateLivyServerResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public CreateLivyServerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateLivyServerResponseBodyData extends TeaModel {
        /**
         * <p>The JSON Web Token (JWT) used to access the Livy server. This field may be empty if the server has not generated a token. The example is a fictitious token.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJleGFtcGxlIn0.example-signature</p>
         */
        @NameInMap("accessToken")
        public String accessToken;

        /**
         * <p>The identifier of the compute cluster on which the Livy server runs. This field may be empty if the instance has not started.</p>
         * 
         * <strong>example:</strong>
         * <p>AT-120N</p>
         */
        @NameInMap("cluster")
        public String cluster;

        /**
         * <p>The configuration of the Livy server. The value is a JSON object string where both the key and value of each item are strings.</p>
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
         * <p>The ID of the MaxCompute instance on which the Livy server runs. This field may be empty if the instance has not started.</p>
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
         * <p>The name of the compute quota defined in the legacy version. The create operation may not return this field. You can call GetLivyServer to query quotaNickName.</p>
         * 
         * <strong>example:</strong>
         * <p>spark_demo_quota</p>
         */
        @NameInMap("quota")
        public String quota;

        /**
         * <p>When the creation request is returned, the status is Waiting, which indicates that the server is waiting to start. Call GetLivyServer to query the subsequent status.</p>
         * 
         * <strong>example:</strong>
         * <p>Waiting</p>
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
         * <p>The account type of the user to which the Livy server belongs. A value of customer indicates an Alibaba Cloud account, sub indicates a RAM user, and AssumedRoleUser indicates a Security Token Service (STS) temporary identity.</p>
         * 
         * <strong>example:</strong>
         * <p>customer</p>
         */
        @NameInMap("userType")
        public String userType;

        public static CreateLivyServerResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateLivyServerResponseBodyData self = new CreateLivyServerResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateLivyServerResponseBodyData setAccessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }
        public String getAccessToken() {
            return this.accessToken;
        }

        public CreateLivyServerResponseBodyData setCluster(String cluster) {
            this.cluster = cluster;
            return this;
        }
        public String getCluster() {
            return this.cluster;
        }

        public CreateLivyServerResponseBodyData setConfig(String config) {
            this.config = config;
            return this;
        }
        public String getConfig() {
            return this.config;
        }

        public CreateLivyServerResponseBodyData setErrorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }
        public String getErrorMsg() {
            return this.errorMsg;
        }

        public CreateLivyServerResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public CreateLivyServerResponseBodyData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public CreateLivyServerResponseBodyData setInstId(String instId) {
            this.instId = instId;
            return this;
        }
        public String getInstId() {
            return this.instId;
        }

        public CreateLivyServerResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateLivyServerResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public CreateLivyServerResponseBodyData setQuota(String quota) {
            this.quota = quota;
            return this;
        }
        public String getQuota() {
            return this.quota;
        }

        public CreateLivyServerResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CreateLivyServerResponseBodyData setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public CreateLivyServerResponseBodyData setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public CreateLivyServerResponseBodyData setUserType(String userType) {
            this.userType = userType;
            return this;
        }
        public String getUserType() {
            return this.userType;
        }

    }

}
