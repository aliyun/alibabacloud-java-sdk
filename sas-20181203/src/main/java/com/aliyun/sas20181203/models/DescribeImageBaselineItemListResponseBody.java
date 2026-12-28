// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeImageBaselineItemListResponseBody extends TeaModel {
    /**
     * <p>The list of image baseline data.</p>
     */
    @NameInMap("BaselineItemInfos")
    public java.util.List<DescribeImageBaselineItemListResponseBodyBaselineItemInfos> baselineItemInfos;

    /**
     * <p>The pagination information of the query result.</p>
     */
    @NameInMap("PageInfo")
    public DescribeImageBaselineItemListResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>24A20733-10A0-4AF6-BE6B-E3322413****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeImageBaselineItemListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeImageBaselineItemListResponseBody self = new DescribeImageBaselineItemListResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeImageBaselineItemListResponseBody setBaselineItemInfos(java.util.List<DescribeImageBaselineItemListResponseBodyBaselineItemInfos> baselineItemInfos) {
        this.baselineItemInfos = baselineItemInfos;
        return this;
    }
    public java.util.List<DescribeImageBaselineItemListResponseBodyBaselineItemInfos> getBaselineItemInfos() {
        return this.baselineItemInfos;
    }

    public DescribeImageBaselineItemListResponseBody setPageInfo(DescribeImageBaselineItemListResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public DescribeImageBaselineItemListResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public DescribeImageBaselineItemListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeImageBaselineItemListResponseBodyBaselineItemInfos extends TeaModel {
        /**
         * <p>The alias of the primary baseline category.</p>
         * 
         * <strong>example:</strong>
         * <p>AccessKey leak</p>
         */
        @NameInMap("BaselineClassAlias")
        public String baselineClassAlias;

        /**
         * <p>The key of the primary baseline category.</p>
         * 
         * <strong>example:</strong>
         * <p>ak_leak</p>
         */
        @NameInMap("BaselineClassKey")
        public String baselineClassKey;

        /**
         * <p>The alias of the baseline sub-item.</p>
         * 
         * <strong>example:</strong>
         * <p>AccessKey leak</p>
         */
        @NameInMap("BaselineItemAlias")
        public String baselineItemAlias;

        /**
         * <p>The key of the baseline sub-item.</p>
         * 
         * <strong>example:</strong>
         * <p>ak_leak</p>
         */
        @NameInMap("BaselineItemKey")
        public String baselineItemKey;

        /**
         * <p>The alias of the primary baseline name.</p>
         * 
         * <strong>example:</strong>
         * <p>AccessKey leak</p>
         */
        @NameInMap("BaselineNameAlias")
        public String baselineNameAlias;

        /**
         * <p>The key of the primary baseline name.</p>
         * 
         * <strong>example:</strong>
         * <p>ak_leak</p>
         */
        @NameInMap("BaselineNameKey")
        public String baselineNameKey;

        /**
         * <p>The fix status of the baseline risk. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: unfixed</li>
         * <li><strong>1</strong>: fixed</li>
         * <li><strong>2</strong>: pending verification</li>
         * <li><strong>3</strong>: fix failed</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The whitelist status of the baseline check item. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: not whitelisted</li>
         * <li><strong>1</strong>: whitelisted</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("WhiteList")
        public Integer whiteList;

        public static DescribeImageBaselineItemListResponseBodyBaselineItemInfos build(java.util.Map<String, ?> map) throws Exception {
            DescribeImageBaselineItemListResponseBodyBaselineItemInfos self = new DescribeImageBaselineItemListResponseBodyBaselineItemInfos();
            return TeaModel.build(map, self);
        }

        public DescribeImageBaselineItemListResponseBodyBaselineItemInfos setBaselineClassAlias(String baselineClassAlias) {
            this.baselineClassAlias = baselineClassAlias;
            return this;
        }
        public String getBaselineClassAlias() {
            return this.baselineClassAlias;
        }

        public DescribeImageBaselineItemListResponseBodyBaselineItemInfos setBaselineClassKey(String baselineClassKey) {
            this.baselineClassKey = baselineClassKey;
            return this;
        }
        public String getBaselineClassKey() {
            return this.baselineClassKey;
        }

        public DescribeImageBaselineItemListResponseBodyBaselineItemInfos setBaselineItemAlias(String baselineItemAlias) {
            this.baselineItemAlias = baselineItemAlias;
            return this;
        }
        public String getBaselineItemAlias() {
            return this.baselineItemAlias;
        }

        public DescribeImageBaselineItemListResponseBodyBaselineItemInfos setBaselineItemKey(String baselineItemKey) {
            this.baselineItemKey = baselineItemKey;
            return this;
        }
        public String getBaselineItemKey() {
            return this.baselineItemKey;
        }

        public DescribeImageBaselineItemListResponseBodyBaselineItemInfos setBaselineNameAlias(String baselineNameAlias) {
            this.baselineNameAlias = baselineNameAlias;
            return this;
        }
        public String getBaselineNameAlias() {
            return this.baselineNameAlias;
        }

        public DescribeImageBaselineItemListResponseBodyBaselineItemInfos setBaselineNameKey(String baselineNameKey) {
            this.baselineNameKey = baselineNameKey;
            return this;
        }
        public String getBaselineNameKey() {
            return this.baselineNameKey;
        }

        public DescribeImageBaselineItemListResponseBodyBaselineItemInfos setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public DescribeImageBaselineItemListResponseBodyBaselineItemInfos setWhiteList(Integer whiteList) {
            this.whiteList = whiteList;
            return this;
        }
        public Integer getWhiteList() {
            return this.whiteList;
        }

    }

    public static class DescribeImageBaselineItemListResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of entries returned on the current page in a paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The page number of the current page in a paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The maximum number of entries returned per page in a paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>253</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static DescribeImageBaselineItemListResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            DescribeImageBaselineItemListResponseBodyPageInfo self = new DescribeImageBaselineItemListResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public DescribeImageBaselineItemListResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public DescribeImageBaselineItemListResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public DescribeImageBaselineItemListResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public DescribeImageBaselineItemListResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
