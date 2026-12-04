// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListEndpointByRegionResponseBody extends TeaModel {
    /**
     * <p>The MaxCompute service and Tunnel endpoints for various network types in the region.</p>
     */
    @NameInMap("data")
    public ListEndpointByRegionResponseBodyData data;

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
     * <p>The HTTP status code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>EFAB5AA9-394A-5B28-81FB-A32F03C4DD13</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListEndpointByRegionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEndpointByRegionResponseBody self = new ListEndpointByRegionResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEndpointByRegionResponseBody setData(ListEndpointByRegionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListEndpointByRegionResponseBodyData getData() {
        return this.data;
    }

    public ListEndpointByRegionResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListEndpointByRegionResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListEndpointByRegionResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListEndpointByRegionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListEndpointByRegionResponseBodyDataClassic extends TeaModel {
        /**
         * <p>The endpoint used to access the MaxCompute service over the Alibaba Cloud product interconnect network.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://service.cn-hangzhou-intranet.maxcompute.aliyun-inc.com/api">https://service.cn-hangzhou-intranet.maxcompute.aliyun-inc.com/api</a></p>
         */
        @NameInMap("mcEndpoint")
        public String mcEndpoint;

        /**
         * <p>The endpoint used for Tunnel data transfer over the Alibaba Cloud product interconnect network.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://dt.cn-hangzhou-intranet.maxcompute.aliyun-inc.com">https://dt.cn-hangzhou-intranet.maxcompute.aliyun-inc.com</a></p>
         */
        @NameInMap("tunnelEndpoint")
        public String tunnelEndpoint;

        public static ListEndpointByRegionResponseBodyDataClassic build(java.util.Map<String, ?> map) throws Exception {
            ListEndpointByRegionResponseBodyDataClassic self = new ListEndpointByRegionResponseBodyDataClassic();
            return TeaModel.build(map, self);
        }

        public ListEndpointByRegionResponseBodyDataClassic setMcEndpoint(String mcEndpoint) {
            this.mcEndpoint = mcEndpoint;
            return this;
        }
        public String getMcEndpoint() {
            return this.mcEndpoint;
        }

        public ListEndpointByRegionResponseBodyDataClassic setTunnelEndpoint(String tunnelEndpoint) {
            this.tunnelEndpoint = tunnelEndpoint;
            return this;
        }
        public String getTunnelEndpoint() {
            return this.tunnelEndpoint;
        }

    }

    public static class ListEndpointByRegionResponseBodyDataExternal extends TeaModel {
        /**
         * <p>The endpoint for public network access to the MaxCompute service.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://service.cn-hangzhou.maxcompute.aliyun.com/api">https://service.cn-hangzhou.maxcompute.aliyun.com/api</a></p>
         */
        @NameInMap("mcEndpoint")
        public String mcEndpoint;

        /**
         * <p>The endpoint used for Tunnel data transfer over the Internet.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://dt.cn-hangzhou.maxcompute.aliyun.com">https://dt.cn-hangzhou.maxcompute.aliyun.com</a></p>
         */
        @NameInMap("tunnelEndpoint")
        public String tunnelEndpoint;

        public static ListEndpointByRegionResponseBodyDataExternal build(java.util.Map<String, ?> map) throws Exception {
            ListEndpointByRegionResponseBodyDataExternal self = new ListEndpointByRegionResponseBodyDataExternal();
            return TeaModel.build(map, self);
        }

        public ListEndpointByRegionResponseBodyDataExternal setMcEndpoint(String mcEndpoint) {
            this.mcEndpoint = mcEndpoint;
            return this;
        }
        public String getMcEndpoint() {
            return this.mcEndpoint;
        }

        public ListEndpointByRegionResponseBodyDataExternal setTunnelEndpoint(String tunnelEndpoint) {
            this.tunnelEndpoint = tunnelEndpoint;
            return this;
        }
        public String getTunnelEndpoint() {
            return this.tunnelEndpoint;
        }

    }

    public static class ListEndpointByRegionResponseBodyDataVpc extends TeaModel {
        /**
         * <p>The endpoint used to access the MaxCompute service over a VPC.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://service.cn-hangzhou-vpc.maxcompute.aliyun-inc.com/api">https://service.cn-hangzhou-vpc.maxcompute.aliyun-inc.com/api</a></p>
         */
        @NameInMap("mcEndpoint")
        public String mcEndpoint;

        /**
         * <p>The endpoint used for Tunnel data transfer over a VPC.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://dt.cn-hangzhou-vpc.maxcompute.aliyun-inc.com">https://dt.cn-hangzhou-vpc.maxcompute.aliyun-inc.com</a></p>
         */
        @NameInMap("tunnelEndpoint")
        public String tunnelEndpoint;

        public static ListEndpointByRegionResponseBodyDataVpc build(java.util.Map<String, ?> map) throws Exception {
            ListEndpointByRegionResponseBodyDataVpc self = new ListEndpointByRegionResponseBodyDataVpc();
            return TeaModel.build(map, self);
        }

        public ListEndpointByRegionResponseBodyDataVpc setMcEndpoint(String mcEndpoint) {
            this.mcEndpoint = mcEndpoint;
            return this;
        }
        public String getMcEndpoint() {
            return this.mcEndpoint;
        }

        public ListEndpointByRegionResponseBodyDataVpc setTunnelEndpoint(String tunnelEndpoint) {
            this.tunnelEndpoint = tunnelEndpoint;
            return this;
        }
        public String getTunnelEndpoint() {
            return this.tunnelEndpoint;
        }

    }

    public static class ListEndpointByRegionResponseBodyData extends TeaModel {
        /**
         * <p>The MaxCompute service and Tunnel endpoints for the Alibaba Cloud product interconnect network. The API retains the classic field name.</p>
         */
        @NameInMap("classic")
        public ListEndpointByRegionResponseBodyDataClassic classic;

        /**
         * <p>The MaxCompute service and Tunnel endpoints for the Internet.</p>
         */
        @NameInMap("external")
        public ListEndpointByRegionResponseBodyDataExternal external;

        /**
         * <p>The ID of the MaxCompute region to which these endpoints belong.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The MaxCompute service and Tunnel endpoints for Virtual Private Cloud (VPC).</p>
         */
        @NameInMap("vpc")
        public ListEndpointByRegionResponseBodyDataVpc vpc;

        public static ListEndpointByRegionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListEndpointByRegionResponseBodyData self = new ListEndpointByRegionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListEndpointByRegionResponseBodyData setClassic(ListEndpointByRegionResponseBodyDataClassic classic) {
            this.classic = classic;
            return this;
        }
        public ListEndpointByRegionResponseBodyDataClassic getClassic() {
            return this.classic;
        }

        public ListEndpointByRegionResponseBodyData setExternal(ListEndpointByRegionResponseBodyDataExternal external) {
            this.external = external;
            return this;
        }
        public ListEndpointByRegionResponseBodyDataExternal getExternal() {
            return this.external;
        }

        public ListEndpointByRegionResponseBodyData setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListEndpointByRegionResponseBodyData setVpc(ListEndpointByRegionResponseBodyDataVpc vpc) {
            this.vpc = vpc;
            return this;
        }
        public ListEndpointByRegionResponseBodyDataVpc getVpc() {
            return this.vpc;
        }

    }

}
