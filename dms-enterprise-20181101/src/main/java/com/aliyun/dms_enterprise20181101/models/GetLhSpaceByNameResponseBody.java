// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class GetLhSpaceByNameResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The data warehouse development project workspace.</p>
     */
    @NameInMap("LakehouseSpace")
    public GetLhSpaceByNameResponseBodyLakehouseSpace lakehouseSpace;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>FE8CA4A8-AB2D-55B7-BD30-01A4609F40D8</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The request is successful.</li>
     * <li><strong>false</strong>: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetLhSpaceByNameResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLhSpaceByNameResponseBody self = new GetLhSpaceByNameResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLhSpaceByNameResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetLhSpaceByNameResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetLhSpaceByNameResponseBody setLakehouseSpace(GetLhSpaceByNameResponseBodyLakehouseSpace lakehouseSpace) {
        this.lakehouseSpace = lakehouseSpace;
        return this;
    }
    public GetLhSpaceByNameResponseBodyLakehouseSpace getLakehouseSpace() {
        return this.lakehouseSpace;
    }

    public GetLhSpaceByNameResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetLhSpaceByNameResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetLhSpaceByNameResponseBodyLakehouseSpace extends TeaModel {
        /**
         * <p>The user ID of the project workspace creator.</p>
         * 
         * <strong>example:</strong>
         * <p>51***</p>
         */
        @NameInMap("CreatorId")
        public String creatorId;

        /**
         * <p>The description of the project workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The database ID of the development database.</p>
         * 
         * <strong>example:</strong>
         * <p>2435****</p>
         */
        @NameInMap("DevDbId")
        public Integer devDbId;

        /**
         * <p>The database type. Currently, only the following types are supported:</p>
         * <ul>
         * <li><strong>14</strong>: AnalyticDB for MySQL</li>
         * <li><strong>18</strong>: AnalyticDB for PostgreSQL</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>14</p>
         */
        @NameInMap("DwDbType")
        public String dwDbType;

        /**
         * <p>The ID of the project workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Indicates whether the project workspace is deleted. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The project workspace is deleted.</li>
         * <li><strong>false</strong>: The project workspace is not deleted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsDeleted")
        public Boolean isDeleted;

        /**
         * <p>The mode of the project workspace. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: simple mode</li>
         * <li><strong>1</strong>: standard mode</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Mode")
        public Integer mode;

        /**
         * <p>The database ID of the production database.</p>
         * 
         * <strong>example:</strong>
         * <p>2442****</p>
         */
        @NameInMap("ProdDbId")
        public Integer prodDbId;

        /**
         * <p>The project workspace configuration. The following configuration items are supported:</p>
         * <ul>
         * <li><strong>skipManualRunCheck</strong>: Skips security rule checks for trial runs.</li>
         * <li><strong>skipPublishApprove</strong>: Skips approval for publishing and O&amp;M operations.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;skipManualRunCheck&quot;:true,&quot;skipPublishApprove&quot;:true}</p>
         */
        @NameInMap("SpaceConfig")
        public String spaceConfig;

        /**
         * <p>The name of the project workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>test_space</p>
         */
        @NameInMap("SpaceName")
        public String spaceName;

        /**
         * <p>The tenant ID of the project workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>3***</p>
         */
        @NameInMap("TenantId")
        public String tenantId;

        public static GetLhSpaceByNameResponseBodyLakehouseSpace build(java.util.Map<String, ?> map) throws Exception {
            GetLhSpaceByNameResponseBodyLakehouseSpace self = new GetLhSpaceByNameResponseBodyLakehouseSpace();
            return TeaModel.build(map, self);
        }

        public GetLhSpaceByNameResponseBodyLakehouseSpace setCreatorId(String creatorId) {
            this.creatorId = creatorId;
            return this;
        }
        public String getCreatorId() {
            return this.creatorId;
        }

        public GetLhSpaceByNameResponseBodyLakehouseSpace setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetLhSpaceByNameResponseBodyLakehouseSpace setDevDbId(Integer devDbId) {
            this.devDbId = devDbId;
            return this;
        }
        public Integer getDevDbId() {
            return this.devDbId;
        }

        public GetLhSpaceByNameResponseBodyLakehouseSpace setDwDbType(String dwDbType) {
            this.dwDbType = dwDbType;
            return this;
        }
        public String getDwDbType() {
            return this.dwDbType;
        }

        public GetLhSpaceByNameResponseBodyLakehouseSpace setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetLhSpaceByNameResponseBodyLakehouseSpace setIsDeleted(Boolean isDeleted) {
            this.isDeleted = isDeleted;
            return this;
        }
        public Boolean getIsDeleted() {
            return this.isDeleted;
        }

        public GetLhSpaceByNameResponseBodyLakehouseSpace setMode(Integer mode) {
            this.mode = mode;
            return this;
        }
        public Integer getMode() {
            return this.mode;
        }

        public GetLhSpaceByNameResponseBodyLakehouseSpace setProdDbId(Integer prodDbId) {
            this.prodDbId = prodDbId;
            return this;
        }
        public Integer getProdDbId() {
            return this.prodDbId;
        }

        public GetLhSpaceByNameResponseBodyLakehouseSpace setSpaceConfig(String spaceConfig) {
            this.spaceConfig = spaceConfig;
            return this;
        }
        public String getSpaceConfig() {
            return this.spaceConfig;
        }

        public GetLhSpaceByNameResponseBodyLakehouseSpace setSpaceName(String spaceName) {
            this.spaceName = spaceName;
            return this;
        }
        public String getSpaceName() {
            return this.spaceName;
        }

        public GetLhSpaceByNameResponseBodyLakehouseSpace setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

    }

}
