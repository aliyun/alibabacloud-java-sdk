// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetNetworkLinkResponseBody extends TeaModel {
    /**
     * <p>The business data of the network connectivity.</p>
     */
    @NameInMap("data")
    public GetNetworkLinkResponseBodyData data;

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
     * <p>The unique identifier of the API request. You can use this ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetNetworkLinkResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetNetworkLinkResponseBody self = new GetNetworkLinkResponseBody();
        return TeaModel.build(map, self);
    }

    public GetNetworkLinkResponseBody setData(GetNetworkLinkResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetNetworkLinkResponseBodyData getData() {
        return this.data;
    }

    public GetNetworkLinkResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetNetworkLinkResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetNetworkLinkResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetNetworkLinkResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetNetworkLinkResponseBodyDataPassthroughProperties extends TeaModel {
        /**
         * <p>The ID of the security group used by the passthrough connection.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-2ze9v7m3p6k8x4t1s2ab</p>
         */
        @NameInMap("securityGroup")
        public String securityGroup;

        /**
         * <p>The ID of the vSwitch used by the passthrough connection.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-2ze9v7m3p6k8x4t1s2ab</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        public static GetNetworkLinkResponseBodyDataPassthroughProperties build(java.util.Map<String, ?> map) throws Exception {
            GetNetworkLinkResponseBodyDataPassthroughProperties self = new GetNetworkLinkResponseBodyDataPassthroughProperties();
            return TeaModel.build(map, self);
        }

        public GetNetworkLinkResponseBodyDataPassthroughProperties setSecurityGroup(String securityGroup) {
            this.securityGroup = securityGroup;
            return this;
        }
        public String getSecurityGroup() {
            return this.securityGroup;
        }

        public GetNetworkLinkResponseBodyDataPassthroughProperties setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

    }

    public static class GetNetworkLinkResponseBodyDataReverseaccessProperties extends TeaModel {
        /**
         * <p>The destination IP address or domain name and port for reverse access. Multiple destinations are separated by semicolons.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10:443</p>
         */
        @NameInMap("target")
        public String target;

        /**
         * <p>The active zone ID of the reverse access network connectivity.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing-a</p>
         */
        @NameInMap("zoneId")
        public String zoneId;

        public static GetNetworkLinkResponseBodyDataReverseaccessProperties build(java.util.Map<String, ?> map) throws Exception {
            GetNetworkLinkResponseBodyDataReverseaccessProperties self = new GetNetworkLinkResponseBodyDataReverseaccessProperties();
            return TeaModel.build(map, self);
        }

        public GetNetworkLinkResponseBodyDataReverseaccessProperties setTarget(String target) {
            this.target = target;
            return this;
        }
        public String getTarget() {
            return this.target;
        }

        public GetNetworkLinkResponseBodyDataReverseaccessProperties setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class GetNetworkLinkResponseBodyData extends TeaModel {
        /**
         * <p>The creation time of the network connectivity. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1661914382000</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The name of the network connectivity.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics-vpc-link</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The network configurations of the passthrough network connectivity, including the vSwitch and security group.</p>
         */
        @NameInMap("passthroughProperties")
        public GetNetworkLinkResponseBodyDataPassthroughProperties passthroughProperties;

        /**
         * <p>The region ID of the network connectivity.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The configurations of the reverse access network connectivity, including the destination address and active zone.</p>
         */
        @NameInMap("reverseaccessProperties")
        public GetNetworkLinkResponseBodyDataReverseaccessProperties reverseaccessProperties;

        /**
         * <p>The current status of the network connectivity.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The type of the network connectivity, such as PASSTHROUGH or reverse access (REVERSEACCESS).</p>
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

        public static GetNetworkLinkResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetNetworkLinkResponseBodyData self = new GetNetworkLinkResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetNetworkLinkResponseBodyData setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetNetworkLinkResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetNetworkLinkResponseBodyData setPassthroughProperties(GetNetworkLinkResponseBodyDataPassthroughProperties passthroughProperties) {
            this.passthroughProperties = passthroughProperties;
            return this;
        }
        public GetNetworkLinkResponseBodyDataPassthroughProperties getPassthroughProperties() {
            return this.passthroughProperties;
        }

        public GetNetworkLinkResponseBodyData setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public GetNetworkLinkResponseBodyData setReverseaccessProperties(GetNetworkLinkResponseBodyDataReverseaccessProperties reverseaccessProperties) {
            this.reverseaccessProperties = reverseaccessProperties;
            return this;
        }
        public GetNetworkLinkResponseBodyDataReverseaccessProperties getReverseaccessProperties() {
            return this.reverseaccessProperties;
        }

        public GetNetworkLinkResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetNetworkLinkResponseBodyData setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetNetworkLinkResponseBodyData setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

}
