// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class DescribeCouponRequest extends TeaModel {
    /**
     * <p>The coupon ID.</p>
     * 
     * <strong>example:</strong>
     * <p>351430260343</p>
     */
    @NameInMap("CouponId")
    public Long couponId;

    /**
     * <p>The coupon code.</p>
     * 
     * <strong>example:</strong>
     * <p>554863270150</p>
     */
    @NameInMap("CouponNo")
    public String couponNo;

    /**
     * <p>The list of coupon template IDs.</p>
     */
    @NameInMap("CouponTemplateIdList")
    public java.util.List<Long> couponTemplateIdList;

    /**
     * <p>The coupon type.</p>
     * 
     * <strong>example:</strong>
     * <p>CERTAIN</p>
     */
    @NameInMap("CouponType")
    public String couponType;

    /**
     * <p>The current page number.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The list of enterprises and accounts. If this parameter is left empty, the coupons of the current account are queried.</p>
     */
    @NameInMap("EcIdAccountIds")
    public java.util.List<DescribeCouponRequestEcIdAccountIds> ecIdAccountIds;

    /**
     * <p>The effective end time, specified as a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1708423156000</p>
     */
    @NameInMap("EffectiveEndTime")
    public Long effectiveEndTime;

    /**
     * <p>The effective start time, specified as a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1684750028000</p>
     */
    @NameInMap("EffectiveStartTime")
    public Long effectiveStartTime;

    /**
     * <p>The expiration end time, specified as a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1708423156000</p>
     */
    @NameInMap("ExpireEndDate")
    public Long expireEndDate;

    /**
     * <p>The expiration start time, specified as a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1684750028000</p>
     */
    @NameInMap("ExpireStartDate")
    public Long expireStartDate;

    /**
     * <p>Specifies whether to include shared coupons.</p>
     */
    @NameInMap("IncludeShare")
    public Boolean includeShare;

    /**
     * <p>The maximum number of entries to return for a single query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The level-1 site information.</p>
     * 
     * <strong>example:</strong>
     * <p>2684201000001</p>
     */
    @NameInMap("Nbid")
    public String nbid;

    /**
     * <p>The token used to start the next query. If this parameter is left empty, no more pages exist.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The number of items per page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The product code.</p>
     * 
     * <strong>example:</strong>
     * <p>sfm</p>
     */
    @NameInMap("ProductCode")
    public String productCode;

    /**
     * <p>The status.</p>
     * 
     * <strong>example:</strong>
     * <p>AVAILABLE</p>
     */
    @NameInMap("Status")
    public String status;

    public static DescribeCouponRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeCouponRequest self = new DescribeCouponRequest();
        return TeaModel.build(map, self);
    }

    public DescribeCouponRequest setCouponId(Long couponId) {
        this.couponId = couponId;
        return this;
    }
    public Long getCouponId() {
        return this.couponId;
    }

    public DescribeCouponRequest setCouponNo(String couponNo) {
        this.couponNo = couponNo;
        return this;
    }
    public String getCouponNo() {
        return this.couponNo;
    }

    public DescribeCouponRequest setCouponTemplateIdList(java.util.List<Long> couponTemplateIdList) {
        this.couponTemplateIdList = couponTemplateIdList;
        return this;
    }
    public java.util.List<Long> getCouponTemplateIdList() {
        return this.couponTemplateIdList;
    }

    public DescribeCouponRequest setCouponType(String couponType) {
        this.couponType = couponType;
        return this;
    }
    public String getCouponType() {
        return this.couponType;
    }

    public DescribeCouponRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeCouponRequest setEcIdAccountIds(java.util.List<DescribeCouponRequestEcIdAccountIds> ecIdAccountIds) {
        this.ecIdAccountIds = ecIdAccountIds;
        return this;
    }
    public java.util.List<DescribeCouponRequestEcIdAccountIds> getEcIdAccountIds() {
        return this.ecIdAccountIds;
    }

    public DescribeCouponRequest setEffectiveEndTime(Long effectiveEndTime) {
        this.effectiveEndTime = effectiveEndTime;
        return this;
    }
    public Long getEffectiveEndTime() {
        return this.effectiveEndTime;
    }

    public DescribeCouponRequest setEffectiveStartTime(Long effectiveStartTime) {
        this.effectiveStartTime = effectiveStartTime;
        return this;
    }
    public Long getEffectiveStartTime() {
        return this.effectiveStartTime;
    }

    public DescribeCouponRequest setExpireEndDate(Long expireEndDate) {
        this.expireEndDate = expireEndDate;
        return this;
    }
    public Long getExpireEndDate() {
        return this.expireEndDate;
    }

    public DescribeCouponRequest setExpireStartDate(Long expireStartDate) {
        this.expireStartDate = expireStartDate;
        return this;
    }
    public Long getExpireStartDate() {
        return this.expireStartDate;
    }

    public DescribeCouponRequest setIncludeShare(Boolean includeShare) {
        this.includeShare = includeShare;
        return this;
    }
    public Boolean getIncludeShare() {
        return this.includeShare;
    }

    public DescribeCouponRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeCouponRequest setNbid(String nbid) {
        this.nbid = nbid;
        return this;
    }
    public String getNbid() {
        return this.nbid;
    }

    public DescribeCouponRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeCouponRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeCouponRequest setProductCode(String productCode) {
        this.productCode = productCode;
        return this;
    }
    public String getProductCode() {
        return this.productCode;
    }

    public DescribeCouponRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public static class DescribeCouponRequestEcIdAccountIds extends TeaModel {
        /**
         * <p>The list of accessed accounts. If this parameter is left empty, all accounts under the current entity ID are selected.</p>
         */
        @NameInMap("AccountIds")
        public java.util.List<Long> accountIds;

        /**
         * <p>The enterprise entity ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1501603440974415</p>
         */
        @NameInMap("EcId")
        public String ecId;

        public static DescribeCouponRequestEcIdAccountIds build(java.util.Map<String, ?> map) throws Exception {
            DescribeCouponRequestEcIdAccountIds self = new DescribeCouponRequestEcIdAccountIds();
            return TeaModel.build(map, self);
        }

        public DescribeCouponRequestEcIdAccountIds setAccountIds(java.util.List<Long> accountIds) {
            this.accountIds = accountIds;
            return this;
        }
        public java.util.List<Long> getAccountIds() {
            return this.accountIds;
        }

        public DescribeCouponRequestEcIdAccountIds setEcId(String ecId) {
            this.ecId = ecId;
            return this;
        }
        public String getEcId() {
            return this.ecId;
        }

    }

}
