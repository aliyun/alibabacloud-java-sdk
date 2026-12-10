// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetAssetsPropertyItemResponseBody extends TeaModel {
    /**
     * <p>The paging information for a paged query.</p>
     */
    @NameInMap("PageInfo")
    public GetAssetsPropertyItemResponseBodyPageInfo pageInfo;

    /**
     * <p>The collection of Asset Fingerprints aggregation entries.</p>
     */
    @NameInMap("PropertyItems")
    public java.util.List<GetAssetsPropertyItemResponseBodyPropertyItems> propertyItems;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>340D7FC4-D575-1661-8ACD-CFA7BE57****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetAssetsPropertyItemResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAssetsPropertyItemResponseBody self = new GetAssetsPropertyItemResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAssetsPropertyItemResponseBody setPageInfo(GetAssetsPropertyItemResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public GetAssetsPropertyItemResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public GetAssetsPropertyItemResponseBody setPropertyItems(java.util.List<GetAssetsPropertyItemResponseBodyPropertyItems> propertyItems) {
        this.propertyItems = propertyItems;
        return this;
    }
    public java.util.List<GetAssetsPropertyItemResponseBodyPropertyItems> getPropertyItems() {
        return this.propertyItems;
    }

    public GetAssetsPropertyItemResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAssetsPropertyItemResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of Asset Fingerprints aggregation entries displayed on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The current page number during paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The number of Asset Fingerprints aggregation entries returned per page during paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of Asset Fingerprints aggregation entries returned.</p>
         * 
         * <strong>example:</strong>
         * <p>45</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static GetAssetsPropertyItemResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            GetAssetsPropertyItemResponseBodyPageInfo self = new GetAssetsPropertyItemResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public GetAssetsPropertyItemResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public GetAssetsPropertyItemResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public GetAssetsPropertyItemResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public GetAssetsPropertyItemResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

    public static class GetAssetsPropertyItemResponseBodyPropertyItems extends TeaModel {
        /**
         * <p>The number of servers that correspond to the Asset Fingerprints aggregation item.</p>
         * 
         * <strong>example:</strong>
         * <p>23</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The domain name.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>Biz</strong> is set to <strong>web_server</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>localhost</p>
         */
        @NameInMap("Domain")
        public String domain;

        /**
         * <p>The name of the AI tool.</p>
         * 
         * <strong>example:</strong>
         * <p>vllm</p>
         */
        @NameInMap("MiddlewareName")
        public String middlewareName;

        /**
         * <p>The large model service name.</p>
         * 
         * <strong>example:</strong>
         * <p>Deepseek</p>
         */
        @NameInMap("ModelName")
        public String modelName;

        /**
         * <p>The name of the module.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>Biz</strong> is set to <strong>lkm</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>alihids</p>
         */
        @NameInMap("ModuleName")
        public String moduleName;

        /**
         * <p>The path of the startup item.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>Biz</strong> is set to <strong>autorun</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>C:/Program Files/****</p>
         */
        @NameInMap("Path")
        public String path;

        public static GetAssetsPropertyItemResponseBodyPropertyItems build(java.util.Map<String, ?> map) throws Exception {
            GetAssetsPropertyItemResponseBodyPropertyItems self = new GetAssetsPropertyItemResponseBodyPropertyItems();
            return TeaModel.build(map, self);
        }

        public GetAssetsPropertyItemResponseBodyPropertyItems setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public GetAssetsPropertyItemResponseBodyPropertyItems setDomain(String domain) {
            this.domain = domain;
            return this;
        }
        public String getDomain() {
            return this.domain;
        }

        public GetAssetsPropertyItemResponseBodyPropertyItems setMiddlewareName(String middlewareName) {
            this.middlewareName = middlewareName;
            return this;
        }
        public String getMiddlewareName() {
            return this.middlewareName;
        }

        public GetAssetsPropertyItemResponseBodyPropertyItems setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public GetAssetsPropertyItemResponseBodyPropertyItems setModuleName(String moduleName) {
            this.moduleName = moduleName;
            return this;
        }
        public String getModuleName() {
            return this.moduleName;
        }

        public GetAssetsPropertyItemResponseBodyPropertyItems setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

    }

}
