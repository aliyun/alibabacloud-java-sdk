// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListContextModelsResponseBody extends TeaModel {
    /**
     * <p>The list of context model summaries on the current page, sorted in descending order of update time. If no matches are found or the page number is out of bounds, an empty array [] is returned. The summaries do not include <code>sources</code> and <code>updatedAt</code>. To obtain complete information, call GetContextModel.</p>
     */
    @NameInMap("items")
    public java.util.List<ListContextModelsResponseBodyItems> items;

    /**
     * <p>The actual page number that takes effect. If the specified page number is less than 1, it is processed as 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("page")
    public Long page;

    /**
     * <p>The actual page size that takes effect. If the specified value is less than 1, the default value 20 is used. If the specified value is greater than 1000, it is processed as 1000.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("size")
    public Long size;

    /**
     * <p>The total number of context models that meet the filter conditions. This value is not affected by pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListContextModelsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListContextModelsResponseBody self = new ListContextModelsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListContextModelsResponseBody setItems(java.util.List<ListContextModelsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListContextModelsResponseBodyItems> getItems() {
        return this.items;
    }

    public ListContextModelsResponseBody setPage(Long page) {
        this.page = page;
        return this;
    }
    public Long getPage() {
        return this.page;
    }

    public ListContextModelsResponseBody setSize(Long size) {
        this.size = size;
        return this;
    }
    public Long getSize() {
        return this.size;
    }

    public ListContextModelsResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListContextModelsResponseBodyItems extends TeaModel {
        /**
         * <p>The time when the model was created. The time is in RFC 3339 UTC format, such as 2026-07-09T05:33:37Z.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-07-09T05:33:37Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The description of the model. The description can be up to 1,024 characters in length. If no description is specified, an empty string &quot;&quot; is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>End-to-end coverage from order creation to payment</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name. If no display name is set, an empty string <code>&quot;&quot;</code> is returned, and the value is not backfilled with <code>name</code>. When displaying the name, use <code>displayName || name</code> as a fallback.</p>
         * 
         * <strong>example:</strong>
         * <p>Order analysis model</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The identifier of the context model. The identifier is unique within the same Alibaba Cloud account and cannot be modified after creation. It can be passed as a path parameter to operations such as GetContextModel.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        @NameInMap("name")
        public String name;

        public static ListContextModelsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListContextModelsResponseBodyItems self = new ListContextModelsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListContextModelsResponseBodyItems setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListContextModelsResponseBodyItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListContextModelsResponseBodyItems setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListContextModelsResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
