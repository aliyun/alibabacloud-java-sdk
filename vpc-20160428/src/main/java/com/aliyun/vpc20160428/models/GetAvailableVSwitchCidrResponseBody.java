// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vpc20160428.models;

import com.aliyun.tea.*;

public class GetAvailableVSwitchCidrResponseBody extends TeaModel {
    /**
     * <p>The list of available vSwitch CIDR blocks.</p>
     */
    @NameInMap("AvailableCidrs")
    public java.util.List<GetAvailableVSwitchCidrResponseBodyAvailableCidrs> availableCidrs;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>C6532AA8-D0F7-497F-A8EE-094126D441F5</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public String totalCount;

    public static GetAvailableVSwitchCidrResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAvailableVSwitchCidrResponseBody self = new GetAvailableVSwitchCidrResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAvailableVSwitchCidrResponseBody setAvailableCidrs(java.util.List<GetAvailableVSwitchCidrResponseBodyAvailableCidrs> availableCidrs) {
        this.availableCidrs = availableCidrs;
        return this;
    }
    public java.util.List<GetAvailableVSwitchCidrResponseBodyAvailableCidrs> getAvailableCidrs() {
        return this.availableCidrs;
    }

    public GetAvailableVSwitchCidrResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetAvailableVSwitchCidrResponseBody setTotalCount(String totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public String getTotalCount() {
        return this.totalCount;
    }

    public static class GetAvailableVSwitchCidrResponseBodyAvailableCidrs extends TeaModel {
        /**
         * <p>The available vSwitch CIDR block.</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.0.0/24</p>
         */
        @NameInMap("CidrBlock")
        public String cidrBlock;

        /**
         * <p>The instance ID of the IPAM applicable scope.</p>
         * <p>If the specified VPC is in an IPAM applicable scope where vSwitch conflict detection is enabled, this information is included in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>ipam-scope-glfmcyldpm8lsy****</p>
         */
        @NameInMap("IpamScopeId")
        public String ipamScopeId;

        public static GetAvailableVSwitchCidrResponseBodyAvailableCidrs build(java.util.Map<String, ?> map) throws Exception {
            GetAvailableVSwitchCidrResponseBodyAvailableCidrs self = new GetAvailableVSwitchCidrResponseBodyAvailableCidrs();
            return TeaModel.build(map, self);
        }

        public GetAvailableVSwitchCidrResponseBodyAvailableCidrs setCidrBlock(String cidrBlock) {
            this.cidrBlock = cidrBlock;
            return this;
        }
        public String getCidrBlock() {
            return this.cidrBlock;
        }

        public GetAvailableVSwitchCidrResponseBodyAvailableCidrs setIpamScopeId(String ipamScopeId) {
            this.ipamScopeId = ipamScopeId;
            return this;
        }
        public String getIpamScopeId() {
            return this.ipamScopeId;
        }

    }

}
