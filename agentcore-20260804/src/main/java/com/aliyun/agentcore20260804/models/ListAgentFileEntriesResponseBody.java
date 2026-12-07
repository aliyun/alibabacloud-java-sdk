// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListAgentFileEntriesResponseBody extends TeaModel {
    /**
     * <p>The business result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The HTTP status code returned by the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The items on the current page that meet the conditions, including only the direct children of the current directory.</p>
     */
    @NameInMap("items")
    public java.util.List<ListAgentFileEntriesResponseBodyItems> items;

    /**
     * <p>The actual number of items per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The result description of the call.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The token for the next page. This parameter is empty for the last page.</p>
     * 
     * <strong>example:</strong>
     * <p>page-token-02</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the request, which can be used to locate the call record.</p>
     * 
     * <strong>example:</strong>
     * <p>req-example</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    /**
     * <p>The total number of direct children in the current directory that meet the filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>21</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static ListAgentFileEntriesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAgentFileEntriesResponseBody self = new ListAgentFileEntriesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAgentFileEntriesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListAgentFileEntriesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListAgentFileEntriesResponseBody setItems(java.util.List<ListAgentFileEntriesResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListAgentFileEntriesResponseBodyItems> getItems() {
        return this.items;
    }

    public ListAgentFileEntriesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAgentFileEntriesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListAgentFileEntriesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAgentFileEntriesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAgentFileEntriesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListAgentFileEntriesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListAgentFileEntriesResponseBodyItems extends TeaModel {
        /**
         * <p>The item type. Valid values:</p>
         * <ul>
         * <li>FILE: File.</li>
         * <li>DIRECTORY: Directory.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FILE</p>
         */
        @NameInMap("kind")
        public String kind;

        /**
         * <p>The time when the item was last modified, in RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-30T01:00:00Z</p>
         */
        @NameInMap("lastModified")
        public String lastModified;

        /**
         * <p>The display name of the item.</p>
         * 
         * <strong>example:</strong>
         * <p>notes.txt</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The path of the item in the selected file space. Directory paths end with /.</p>
         * 
         * <strong>example:</strong>
         * <p>/data/notes.txt</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>Specifies whether the file supports text preview.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("previewable")
        public Boolean previewable;

        /**
         * <p>The size of the file, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>256</p>
         */
        @NameInMap("sizeBytes")
        public Long sizeBytes;

        public static ListAgentFileEntriesResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListAgentFileEntriesResponseBodyItems self = new ListAgentFileEntriesResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListAgentFileEntriesResponseBodyItems setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public ListAgentFileEntriesResponseBodyItems setLastModified(String lastModified) {
            this.lastModified = lastModified;
            return this;
        }
        public String getLastModified() {
            return this.lastModified;
        }

        public ListAgentFileEntriesResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAgentFileEntriesResponseBodyItems setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ListAgentFileEntriesResponseBodyItems setPreviewable(Boolean previewable) {
            this.previewable = previewable;
            return this;
        }
        public Boolean getPreviewable() {
            return this.previewable;
        }

        public ListAgentFileEntriesResponseBodyItems setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

    }

}
