// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetDataQualityTemplateResponseBody extends TeaModel {
    /**
     * <p>The data quality rule template.</p>
     */
    @NameInMap("DataQualityTemplate")
    public GetDataQualityTemplateResponseBodyDataQualityTemplate dataQualityTemplate;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0bc14115***159376359</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetDataQualityTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDataQualityTemplateResponseBody self = new GetDataQualityTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDataQualityTemplateResponseBody setDataQualityTemplate(GetDataQualityTemplateResponseBodyDataQualityTemplate dataQualityTemplate) {
        this.dataQualityTemplate = dataQualityTemplate;
        return this;
    }
    public GetDataQualityTemplateResponseBodyDataQualityTemplate getDataQualityTemplate() {
        return this.dataQualityTemplate;
    }

    public GetDataQualityTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetDataQualityTemplateResponseBodyDataQualityTemplate extends TeaModel {
        /**
         * <p>The creation time of the rule template. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1606724043000</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The creator of the data quality rule template.</p>
         * 
         * <strong>example:</strong>
         * <p>238428342865</p>
         */
        @NameInMap("CreateUser")
        public String createUser;

        /**
         * <p>The ID of the data quality rule template.</p>
         * 
         * <strong>example:</strong>
         * <p>USER_DEFINED:2001</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The last modification time of the rule template. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1606724043000</p>
         */
        @NameInMap("ModifyTime")
        public Long modifyTime;

        /**
         * <p>The user who last updated the data quality rule template.</p>
         * 
         * <strong>example:</strong>
         * <p>238428342865</p>
         */
        @NameInMap("ModifyUser")
        public String modifyUser;

        /**
         * <p>The owner of the data quality rule template.</p>
         * 
         * <strong>example:</strong>
         * <p>238428342865</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The project ID.</p>
         * 
         * <strong>example:</strong>
         * <p>97535</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The specific configurations of the data quality rule template. For more information, see <a href="https://help.aliyun.com/document_detail/2963394.html">Data quality spec configuration instructions</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>name: Order table row count check
         * catalog: Data quality/Completeness
         * assertion: &quot;row_count &gt; 0&quot;</p>
         */
        @NameInMap("Spec")
        public String spec;

        public static GetDataQualityTemplateResponseBodyDataQualityTemplate build(java.util.Map<String, ?> map) throws Exception {
            GetDataQualityTemplateResponseBodyDataQualityTemplate self = new GetDataQualityTemplateResponseBodyDataQualityTemplate();
            return TeaModel.build(map, self);
        }

        public GetDataQualityTemplateResponseBodyDataQualityTemplate setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetDataQualityTemplateResponseBodyDataQualityTemplate setCreateUser(String createUser) {
            this.createUser = createUser;
            return this;
        }
        public String getCreateUser() {
            return this.createUser;
        }

        public GetDataQualityTemplateResponseBodyDataQualityTemplate setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetDataQualityTemplateResponseBodyDataQualityTemplate setModifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public Long getModifyTime() {
            return this.modifyTime;
        }

        public GetDataQualityTemplateResponseBodyDataQualityTemplate setModifyUser(String modifyUser) {
            this.modifyUser = modifyUser;
            return this;
        }
        public String getModifyUser() {
            return this.modifyUser;
        }

        public GetDataQualityTemplateResponseBodyDataQualityTemplate setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDataQualityTemplateResponseBodyDataQualityTemplate setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetDataQualityTemplateResponseBodyDataQualityTemplate setSpec(String spec) {
            this.spec = spec;
            return this;
        }
        public String getSpec() {
            return this.spec;
        }

    }

}
