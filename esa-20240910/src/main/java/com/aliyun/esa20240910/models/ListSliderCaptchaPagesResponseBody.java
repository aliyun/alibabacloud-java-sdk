// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListSliderCaptchaPagesResponseBody extends TeaModel {
    /**
     * <p>The list of custom slider pages.</p>
     */
    @NameInMap("Pages")
    public java.util.List<ListSliderCaptchaPagesResponseBodyPages> pages;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>15C66C7B-671A-4297-9187-2C4477247A74</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total count.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static ListSliderCaptchaPagesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSliderCaptchaPagesResponseBody self = new ListSliderCaptchaPagesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSliderCaptchaPagesResponseBody setPages(java.util.List<ListSliderCaptchaPagesResponseBodyPages> pages) {
        this.pages = pages;
        return this;
    }
    public java.util.List<ListSliderCaptchaPagesResponseBodyPages> getPages() {
        return this.pages;
    }

    public ListSliderCaptchaPagesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListSliderCaptchaPagesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListSliderCaptchaPagesResponseBodyPages extends TeaModel {
        /**
         * <p>The ID of the custom slider page.</p>
         * 
         * <strong>example:</strong>
         * <p>50000001</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The name of the custom slider page.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The list of associated site IDs.</p>
         */
        @NameInMap("SiteIds")
        public java.util.List<Long> siteIds;

        public static ListSliderCaptchaPagesResponseBodyPages build(java.util.Map<String, ?> map) throws Exception {
            ListSliderCaptchaPagesResponseBodyPages self = new ListSliderCaptchaPagesResponseBodyPages();
            return TeaModel.build(map, self);
        }

        public ListSliderCaptchaPagesResponseBodyPages setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListSliderCaptchaPagesResponseBodyPages setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListSliderCaptchaPagesResponseBodyPages setSiteIds(java.util.List<Long> siteIds) {
            this.siteIds = siteIds;
            return this;
        }
        public java.util.List<Long> getSiteIds() {
            return this.siteIds;
        }

    }

}
