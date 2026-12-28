// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeVpcForIntranetSyntheticResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <strong>example:</strong>
     * <p>4A1E9D3C-7B20-4F62-9450-3C4E8D7A1F2B</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    @NameInMap("vpcs")
    public java.util.List<DescribeVpcForIntranetSyntheticResponseBodyVpcs> vpcs;

    public static DescribeVpcForIntranetSyntheticResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeVpcForIntranetSyntheticResponseBody self = new DescribeVpcForIntranetSyntheticResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeVpcForIntranetSyntheticResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeVpcForIntranetSyntheticResponseBody setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribeVpcForIntranetSyntheticResponseBody setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribeVpcForIntranetSyntheticResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeVpcForIntranetSyntheticResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeVpcForIntranetSyntheticResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public DescribeVpcForIntranetSyntheticResponseBody setVpcs(java.util.List<DescribeVpcForIntranetSyntheticResponseBodyVpcs> vpcs) {
        this.vpcs = vpcs;
        return this;
    }
    public java.util.List<DescribeVpcForIntranetSyntheticResponseBodyVpcs> getVpcs() {
        return this.vpcs;
    }

    public static class DescribeVpcForIntranetSyntheticResponseBodyVpcs extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>vpc-bp1k7m3n9p2q4r6s8t0uv</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        /**
         * <strong>example:</strong>
         * <p>vpc1</p>
         */
        @NameInMap("vpcName")
        public String vpcName;

        public static DescribeVpcForIntranetSyntheticResponseBodyVpcs build(java.util.Map<String, ?> map) throws Exception {
            DescribeVpcForIntranetSyntheticResponseBodyVpcs self = new DescribeVpcForIntranetSyntheticResponseBodyVpcs();
            return TeaModel.build(map, self);
        }

        public DescribeVpcForIntranetSyntheticResponseBodyVpcs setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public DescribeVpcForIntranetSyntheticResponseBodyVpcs setVpcName(String vpcName) {
            this.vpcName = vpcName;
            return this;
        }
        public String getVpcName() {
            return this.vpcName;
        }

    }

}
