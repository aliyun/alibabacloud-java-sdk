// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListSourceModelsResponseBody extends TeaModel {
    /**
     * <p>The number of SourceModels returned in this request.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("count")
    public Long count;

    /**
     * <p>The list of models on the current page, sorted in descending order by last modified time. If no matching results are found or the page number is out of bounds, an empty array [] is returned.</p>
     */
    @NameInMap("sourceModels")
    public java.util.List<ListSourceModelsResponseBodySourceModels> sourceModels;

    /**
     * <p>The total number of SourceModels that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListSourceModelsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSourceModelsResponseBody self = new ListSourceModelsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSourceModelsResponseBody setCount(Long count) {
        this.count = count;
        return this;
    }
    public Long getCount() {
        return this.count;
    }

    public ListSourceModelsResponseBody setSourceModels(java.util.List<ListSourceModelsResponseBodySourceModels> sourceModels) {
        this.sourceModels = sourceModels;
        return this;
    }
    public java.util.List<ListSourceModelsResponseBodySourceModels> getSourceModels() {
        return this.sourceModels;
    }

    public ListSourceModelsResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListSourceModelsResponseBodySourceModelsProject extends TeaModel {
        /**
         * <p>The description of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>production logs</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The name of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>example-project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>The region ID of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        public static ListSourceModelsResponseBodySourceModelsProject build(java.util.Map<String, ?> map) throws Exception {
            ListSourceModelsResponseBodySourceModelsProject self = new ListSourceModelsResponseBodySourceModelsProject();
            return TeaModel.build(map, self);
        }

        public ListSourceModelsResponseBodySourceModelsProject setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListSourceModelsResponseBodySourceModelsProject setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public ListSourceModelsResponseBodySourceModelsProject setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

    public static class ListSourceModelsResponseBodySourceModels extends TeaModel {
        /**
         * <p>The creation time of the SourceModel. It is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1786083942</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The last modified time of the SourceModel. It is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1786087542</p>
         */
        @NameInMap("lastModifyTime")
        public Long lastModifyTime;

        /**
         * <p>The basic information of the project.</p>
         */
        @NameInMap("project")
        public ListSourceModelsResponseBodySourceModelsProject project;

        public static ListSourceModelsResponseBodySourceModels build(java.util.Map<String, ?> map) throws Exception {
            ListSourceModelsResponseBodySourceModels self = new ListSourceModelsResponseBodySourceModels();
            return TeaModel.build(map, self);
        }

        public ListSourceModelsResponseBodySourceModels setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListSourceModelsResponseBodySourceModels setLastModifyTime(Long lastModifyTime) {
            this.lastModifyTime = lastModifyTime;
            return this;
        }
        public Long getLastModifyTime() {
            return this.lastModifyTime;
        }

        public ListSourceModelsResponseBodySourceModels setProject(ListSourceModelsResponseBodySourceModelsProject project) {
            this.project = project;
            return this;
        }
        public ListSourceModelsResponseBodySourceModelsProject getProject() {
            return this.project;
        }

    }

}
