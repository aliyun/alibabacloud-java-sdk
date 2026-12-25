// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class GetTableDesignProjectInfoResponseBody extends TeaModel {
    /**
     * <p>The error code returned if an exception occurred during the request.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message returned if the call failed.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The schema design project information.</p>
     */
    @NameInMap("ProjectInfo")
    public GetTableDesignProjectInfoResponseBodyProjectInfo projectInfo;

    /**
     * <p>The request ID, which is used to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>48778434-5796-571A-8455-A59146588401</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The request was successful.</li>
     * <li><strong>false</strong>: The request failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetTableDesignProjectInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTableDesignProjectInfoResponseBody self = new GetTableDesignProjectInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTableDesignProjectInfoResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetTableDesignProjectInfoResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetTableDesignProjectInfoResponseBody setProjectInfo(GetTableDesignProjectInfoResponseBodyProjectInfo projectInfo) {
        this.projectInfo = projectInfo;
        return this;
    }
    public GetTableDesignProjectInfoResponseBodyProjectInfo getProjectInfo() {
        return this.projectInfo;
    }

    public GetTableDesignProjectInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetTableDesignProjectInfoResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetTableDesignProjectInfoResponseBodyProjectInfoBaseDatabase extends TeaModel {
        /**
         * <p>The alias of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>Core transaction database</p>
         */
        @NameInMap("Alias")
        public String alias;

        /**
         * <p>The ID of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>11****</p>
         */
        @NameInMap("DbId")
        public Integer dbId;

        /**
         * <p>The type of the database. For more information about the valid values, see <a href="https://help.aliyun.com/document_detail/198106.html">DbType parameter description</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>POLARDB</p>
         */
        @NameInMap("DbType")
        public String dbType;

        /**
         * <p>The environment type. Valid values:</p>
         * <ul>
         * <li><strong>product</strong>: Production environment.</li>
         * <li><strong>dev</strong>: Development environment.</li>
         * <li><strong>pre</strong>: Staging environment.</li>
         * <li><strong>test</strong>: Testing environment.</li>
         * <li><strong>sit</strong>: SIT environment.</li>
         * <li><strong>uat</strong>: UAT environment.</li>
         * <li><strong>pet</strong>: Stress testing environment.</li>
         * <li><strong>stag</strong>: STAG environment.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>dev</p>
         */
        @NameInMap("EnvType")
        public String envType;

        /**
         * <p>Indicates whether the database is a logical database. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Logic")
        public Boolean logic;

        /**
         * <p>The name of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>bk_atc020</p>
         */
        @NameInMap("SchemaName")
        public String schemaName;

        /**
         * <p>The search name of the database.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:schema_name@127.0.XX.XX">schema_name@127.0.XX.XX</a></p>
         */
        @NameInMap("SearchName")
        public String searchName;

        public static GetTableDesignProjectInfoResponseBodyProjectInfoBaseDatabase build(java.util.Map<String, ?> map) throws Exception {
            GetTableDesignProjectInfoResponseBodyProjectInfoBaseDatabase self = new GetTableDesignProjectInfoResponseBodyProjectInfoBaseDatabase();
            return TeaModel.build(map, self);
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfoBaseDatabase setAlias(String alias) {
            this.alias = alias;
            return this;
        }
        public String getAlias() {
            return this.alias;
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfoBaseDatabase setDbId(Integer dbId) {
            this.dbId = dbId;
            return this;
        }
        public Integer getDbId() {
            return this.dbId;
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfoBaseDatabase setDbType(String dbType) {
            this.dbType = dbType;
            return this;
        }
        public String getDbType() {
            return this.dbType;
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfoBaseDatabase setEnvType(String envType) {
            this.envType = envType;
            return this;
        }
        public String getEnvType() {
            return this.envType;
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfoBaseDatabase setLogic(Boolean logic) {
            this.logic = logic;
            return this;
        }
        public Boolean getLogic() {
            return this.logic;
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfoBaseDatabase setSchemaName(String schemaName) {
            this.schemaName = schemaName;
            return this;
        }
        public String getSchemaName() {
            return this.schemaName;
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfoBaseDatabase setSearchName(String searchName) {
            this.searchName = searchName;
            return this;
        }
        public String getSearchName() {
            return this.searchName;
        }

    }

    public static class GetTableDesignProjectInfoResponseBodyProjectInfo extends TeaModel {
        /**
         * <p>The information about the baseline database for changes in the schema design.</p>
         */
        @NameInMap("BaseDatabase")
        public GetTableDesignProjectInfoResponseBodyProjectInfoBaseDatabase baseDatabase;

        /**
         * <p>The user ID of the ticket creator.</p>
         * 
         * <strong>example:</strong>
         * <p>71****</p>
         */
        @NameInMap("CreatorId")
        public Long creatorId;

        /**
         * <p>The description of the schema design project.</p>
         * 
         * <strong>example:</strong>
         * <p>Test</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The time when the ticket was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-04-23 02:57:01</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The time when the ticket was last modified.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-04-23 02:57:01</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The ticket ID.</p>
         * 
         * <strong>example:</strong>
         * <p>95****</p>
         */
        @NameInMap("OrderId")
        public Long orderId;

        /**
         * <p>The project ID.</p>
         * 
         * <strong>example:</strong>
         * <p>12****</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The status of the schema design project. Valid values:</p>
         * <ul>
         * <li><strong>DESIGN</strong>: Designing.</li>
         * <li><strong>PUBLISHED</strong>: Published.</li>
         * <li><strong>CLOSE</strong>: Closed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DESIGN</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The name of the schema design project.</p>
         * 
         * <strong>example:</strong>
         * <p>User growth campaign</p>
         */
        @NameInMap("Title")
        public String title;

        public static GetTableDesignProjectInfoResponseBodyProjectInfo build(java.util.Map<String, ?> map) throws Exception {
            GetTableDesignProjectInfoResponseBodyProjectInfo self = new GetTableDesignProjectInfoResponseBodyProjectInfo();
            return TeaModel.build(map, self);
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfo setBaseDatabase(GetTableDesignProjectInfoResponseBodyProjectInfoBaseDatabase baseDatabase) {
            this.baseDatabase = baseDatabase;
            return this;
        }
        public GetTableDesignProjectInfoResponseBodyProjectInfoBaseDatabase getBaseDatabase() {
            return this.baseDatabase;
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfo setCreatorId(Long creatorId) {
            this.creatorId = creatorId;
            return this;
        }
        public Long getCreatorId() {
            return this.creatorId;
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfo setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfo setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfo setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfo setOrderId(Long orderId) {
            this.orderId = orderId;
            return this;
        }
        public Long getOrderId() {
            return this.orderId;
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfo setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfo setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetTableDesignProjectInfoResponseBodyProjectInfo setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

}
