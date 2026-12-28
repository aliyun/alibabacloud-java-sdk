// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListTagKeysResponseBody extends TeaModel {
    /**
     * <p>The list of tag key information.</p>
     */
    @NameInMap("keys")
    public java.util.List<ListTagKeysResponseBodyKeys> keys;

    /**
     * <p>The maximum number of results returned per page for the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next page. Use this value as the nextToken in subsequent requests. An empty string indicates that no more results are available.</p>
     * 
     * <strong>example:</strong>
     * <p>EzhdgqfM8RY7YIWqz_QZPmOIrdL3HEFmi7DV-h9EaY6z2P0iR2yRttsAJUpvlLne</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListTagKeysResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTagKeysResponseBody self = new ListTagKeysResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTagKeysResponseBody setKeys(java.util.List<ListTagKeysResponseBodyKeys> keys) {
        this.keys = keys;
        return this;
    }
    public java.util.List<ListTagKeysResponseBodyKeys> getKeys() {
        return this.keys;
    }

    public ListTagKeysResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListTagKeysResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public static class ListTagKeysResponseBodyKeys extends TeaModel {
        /**
         * <p>The tag category. Valid values: custom (custom tags) and system (system tags).</p>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        @NameInMap("category")
        public String category;

        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>env</p>
         */
        @NameInMap("key")
        public String key;

        public static ListTagKeysResponseBodyKeys build(java.util.Map<String, ?> map) throws Exception {
            ListTagKeysResponseBodyKeys self = new ListTagKeysResponseBodyKeys();
            return TeaModel.build(map, self);
        }

        public ListTagKeysResponseBodyKeys setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public ListTagKeysResponseBodyKeys setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

    }

}
