// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListPersonalSourcesByObjectResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>The requested resource does not exist</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("page")
    public Long page;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The request tracking ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The referenced sources. The key is the project name, and the value is the list of selected Logstores under the project, which is consistent with the structure submitted during creation. <code>[&quot;*&quot;]</code> indicates all Logstores under the project. Otherwise, it is a list of exact Logstore names. If no source is referenced, an empty object <code>{}</code> is returned.</p>
     */
    @NameInMap("sources")
    public java.util.List<ListPersonalSourcesByObjectResponseBodySources> sources;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    public static ListPersonalSourcesByObjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListPersonalSourcesByObjectResponseBody self = new ListPersonalSourcesByObjectResponseBody();
        return TeaModel.build(map, self);
    }

    public ListPersonalSourcesByObjectResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListPersonalSourcesByObjectResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListPersonalSourcesByObjectResponseBody setPage(Long page) {
        this.page = page;
        return this;
    }
    public Long getPage() {
        return this.page;
    }

    public ListPersonalSourcesByObjectResponseBody setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListPersonalSourcesByObjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListPersonalSourcesByObjectResponseBody setSources(java.util.List<ListPersonalSourcesByObjectResponseBodySources> sources) {
        this.sources = sources;
        return this;
    }
    public java.util.List<ListPersonalSourcesByObjectResponseBodySources> getSources() {
        return this.sources;
    }

    public ListPersonalSourcesByObjectResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListPersonalSourcesByObjectResponseBodySources extends TeaModel {
        /**
         * <p>The pipeline description.</p>
         * 
         * <strong>example:</strong>
         * <p>user-data test user_data_test fa6c967-20260928141235</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The ID of the enterprise knowledge base directory, which recursively includes failed resources in subdirectories.</p>
         * 
         * <strong>example:</strong>
         * <p>root</p>
         */
        @NameInMap("directoryId")
        public String directoryId;

        /**
         * <p>The updated name of the filter view.</p>
         * 
         * <strong>example:</strong>
         * <p>openapi-personal-public-url-7vw69qzc</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The business travel scale of the integrated party.</p>
         * 
         * <strong>example:</strong>
         * <p>read:user,read:repo,write:repo,read:org,read:group</p>
         */
        @NameInMap("scope")
        public String scope;

        /**
         * <p>The ID of the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>src-da170aem1hkj8qfor7ig</p>
         */
        @NameInMap("sourceId")
        public String sourceId;

        /**
         * <p>The type of the skill source.</p>
         * 
         * <strong>example:</strong>
         * <p>BUILTIN</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>The status.</p>
         * 
         * <strong>example:</strong>
         * <p>Stopped</p>
         */
        @NameInMap("status")
        public String status;

        public static ListPersonalSourcesByObjectResponseBodySources build(java.util.Map<String, ?> map) throws Exception {
            ListPersonalSourcesByObjectResponseBodySources self = new ListPersonalSourcesByObjectResponseBodySources();
            return TeaModel.build(map, self);
        }

        public ListPersonalSourcesByObjectResponseBodySources setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListPersonalSourcesByObjectResponseBodySources setDirectoryId(String directoryId) {
            this.directoryId = directoryId;
            return this;
        }
        public String getDirectoryId() {
            return this.directoryId;
        }

        public ListPersonalSourcesByObjectResponseBodySources setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListPersonalSourcesByObjectResponseBodySources setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

        public ListPersonalSourcesByObjectResponseBodySources setSourceId(String sourceId) {
            this.sourceId = sourceId;
            return this;
        }
        public String getSourceId() {
            return this.sourceId;
        }

        public ListPersonalSourcesByObjectResponseBodySources setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public ListPersonalSourcesByObjectResponseBodySources setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
