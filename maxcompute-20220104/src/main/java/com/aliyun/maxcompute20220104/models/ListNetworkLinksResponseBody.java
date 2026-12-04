// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListNetworkLinksResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     */
    @NameInMap("data")
    public ListNetworkLinksResponseBodyData data;

    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidArgument</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListNetworkLinksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListNetworkLinksResponseBody self = new ListNetworkLinksResponseBody();
        return TeaModel.build(map, self);
    }

    public ListNetworkLinksResponseBody setData(ListNetworkLinksResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListNetworkLinksResponseBodyData getData() {
        return this.data;
    }

    public ListNetworkLinksResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListNetworkLinksResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListNetworkLinksResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListNetworkLinksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListNetworkLinksResponseBodyDataNetworkLinkInfoListPassthroughProperties extends TeaModel {
        /**
         * <p>The security group in the selected VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-2ze9v7m3p6k8x4t1s2ab</p>
         */
        @NameInMap("securityGroup")
        public String securityGroup;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-2ze9v7m3p6k8x4t1s2ab</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        public static ListNetworkLinksResponseBodyDataNetworkLinkInfoListPassthroughProperties build(java.util.Map<String, ?> map) throws Exception {
            ListNetworkLinksResponseBodyDataNetworkLinkInfoListPassthroughProperties self = new ListNetworkLinksResponseBodyDataNetworkLinkInfoListPassthroughProperties();
            return TeaModel.build(map, self);
        }

        public ListNetworkLinksResponseBodyDataNetworkLinkInfoListPassthroughProperties setSecurityGroup(String securityGroup) {
            this.securityGroup = securityGroup;
            return this;
        }
        public String getSecurityGroup() {
            return this.securityGroup;
        }

        public ListNetworkLinksResponseBodyDataNetworkLinkInfoListPassthroughProperties setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

    }

    public static class ListNetworkLinksResponseBodyDataNetworkLinkInfoListReverseaccessProperties extends TeaModel {
        /**
         * <p>The destination IP address or domain name and port for reverse access. Multiple destinations are separated by semicolons.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10:443</p>
         */
        @NameInMap("target")
        public String target;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing-a</p>
         */
        @NameInMap("zoneId")
        public String zoneId;

        public static ListNetworkLinksResponseBodyDataNetworkLinkInfoListReverseaccessProperties build(java.util.Map<String, ?> map) throws Exception {
            ListNetworkLinksResponseBodyDataNetworkLinkInfoListReverseaccessProperties self = new ListNetworkLinksResponseBodyDataNetworkLinkInfoListReverseaccessProperties();
            return TeaModel.build(map, self);
        }

        public ListNetworkLinksResponseBodyDataNetworkLinkInfoListReverseaccessProperties setTarget(String target) {
            this.target = target;
            return this;
        }
        public String getTarget() {
            return this.target;
        }

        public ListNetworkLinksResponseBodyDataNetworkLinkInfoListReverseaccessProperties setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class ListNetworkLinksResponseBodyDataNetworkLinkInfoList extends TeaModel {
        /**
         * <p>The creation time of the network connectivity. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1661914382000</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The name of the network link.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics-vpc-link</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The network configuration of the pass-through network connectivity, including the vSwitch and security group. To retrieve this configuration, invoke GetNetworkLink.</p>
         */
        @NameInMap("passthroughProperties")
        public ListNetworkLinksResponseBodyDataNetworkLinkInfoListPassthroughProperties passthroughProperties;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The configuration of the reverse access network connectivity, including the destination address and active zone. To retrieve this configuration, invoke GetNetworkLink.</p>
         */
        @NameInMap("reverseaccessProperties")
        public ListNetworkLinksResponseBodyDataNetworkLinkInfoListReverseaccessProperties reverseaccessProperties;

        /**
         * <p>The status.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The network type.</p>
         * 
         * <strong>example:</strong>
         * <p>PASSTHROUGH</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The ID of the VPC associated with the network connectivity.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-2ze9v7m3p6k8x4t1s2ab</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static ListNetworkLinksResponseBodyDataNetworkLinkInfoList build(java.util.Map<String, ?> map) throws Exception {
            ListNetworkLinksResponseBodyDataNetworkLinkInfoList self = new ListNetworkLinksResponseBodyDataNetworkLinkInfoList();
            return TeaModel.build(map, self);
        }

        public ListNetworkLinksResponseBodyDataNetworkLinkInfoList setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListNetworkLinksResponseBodyDataNetworkLinkInfoList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListNetworkLinksResponseBodyDataNetworkLinkInfoList setPassthroughProperties(ListNetworkLinksResponseBodyDataNetworkLinkInfoListPassthroughProperties passthroughProperties) {
            this.passthroughProperties = passthroughProperties;
            return this;
        }
        public ListNetworkLinksResponseBodyDataNetworkLinkInfoListPassthroughProperties getPassthroughProperties() {
            return this.passthroughProperties;
        }

        public ListNetworkLinksResponseBodyDataNetworkLinkInfoList setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListNetworkLinksResponseBodyDataNetworkLinkInfoList setReverseaccessProperties(ListNetworkLinksResponseBodyDataNetworkLinkInfoListReverseaccessProperties reverseaccessProperties) {
            this.reverseaccessProperties = reverseaccessProperties;
            return this;
        }
        public ListNetworkLinksResponseBodyDataNetworkLinkInfoListReverseaccessProperties getReverseaccessProperties() {
            return this.reverseaccessProperties;
        }

        public ListNetworkLinksResponseBodyDataNetworkLinkInfoList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListNetworkLinksResponseBodyDataNetworkLinkInfoList setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListNetworkLinksResponseBodyDataNetworkLinkInfoList setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class ListNetworkLinksResponseBodyData extends TeaModel {
        /**
         * <p>The list of network link information.</p>
         */
        @NameInMap("networkLinkInfoList")
        public java.util.List<ListNetworkLinksResponseBodyDataNetworkLinkInfoList> networkLinkInfoList;

        public static ListNetworkLinksResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListNetworkLinksResponseBodyData self = new ListNetworkLinksResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListNetworkLinksResponseBodyData setNetworkLinkInfoList(java.util.List<ListNetworkLinksResponseBodyDataNetworkLinkInfoList> networkLinkInfoList) {
            this.networkLinkInfoList = networkLinkInfoList;
            return this;
        }
        public java.util.List<ListNetworkLinksResponseBodyDataNetworkLinkInfoList> getNetworkLinkInfoList() {
            return this.networkLinkInfoList;
        }

    }

}
