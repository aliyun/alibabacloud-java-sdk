// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMmsNetworkBandwidthResponseBody extends TeaModel {
    /**
     * <p>The NetworkLink bandwidth query results.</p>
     */
    @NameInMap("data")
    public GetMmsNetworkBandwidthResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetMmsNetworkBandwidthResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMmsNetworkBandwidthResponseBody self = new GetMmsNetworkBandwidthResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMmsNetworkBandwidthResponseBody setData(GetMmsNetworkBandwidthResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetMmsNetworkBandwidthResponseBodyData getData() {
        return this.data;
    }

    public GetMmsNetworkBandwidthResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetMmsNetworkBandwidthResponseBodyDataDetail extends TeaModel {
        /**
         * <p>The inbound bandwidth, in bit/s.</p>
         * 
         * <strong>example:</strong>
         * <p>2000000</p>
         */
        @NameInMap("in")
        public Double in;

        /**
         * <p>The outbound bandwidth, in bit/s.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000</p>
         */
        @NameInMap("out")
        public Double out;

        /**
         * <p>The timestamp of the data point, specified as a UNIX timestamp in seconds. Adjacent data points are 60 seconds apart.</p>
         * 
         * <strong>example:</strong>
         * <p>1744272600</p>
         */
        @NameInMap("time")
        public Long time;

        public static GetMmsNetworkBandwidthResponseBodyDataDetail build(java.util.Map<String, ?> map) throws Exception {
            GetMmsNetworkBandwidthResponseBodyDataDetail self = new GetMmsNetworkBandwidthResponseBodyDataDetail();
            return TeaModel.build(map, self);
        }

        public GetMmsNetworkBandwidthResponseBodyDataDetail setIn(Double in) {
            this.in = in;
            return this;
        }
        public Double getIn() {
            return this.in;
        }

        public GetMmsNetworkBandwidthResponseBodyDataDetail setOut(Double out) {
            this.out = out;
            return this;
        }
        public Double getOut() {
            return this.out;
        }

        public GetMmsNetworkBandwidthResponseBodyDataDetail setTime(Long time) {
            this.time = time;
            return this;
        }
        public Long getTime() {
            return this.time;
        }

    }

    public static class GetMmsNetworkBandwidthResponseBodyData extends TeaModel {
        /**
         * <p>The per-minute inbound and outbound bandwidth details.</p>
         */
        @NameInMap("detail")
        public java.util.List<GetMmsNetworkBandwidthResponseBodyDataDetail> detail;

        /**
         * <p>The average inbound bandwidth within the query range, in bit/s.</p>
         * 
         * <strong>example:</strong>
         * <p>2000000</p>
         */
        @NameInMap("inAvg")
        public String inAvg;

        /**
         * <p>The effective maximum bandwidth of the NetworkLink, in bit/s. This field may not be returned when the upstream maximum bandwidth query is unavailable.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000</p>
         */
        @NameInMap("maxBandwidth")
        public Double maxBandwidth;

        /**
         * <p>The queried NetworkLink.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-uf6k8qhqykigh8xv1qbe8:cn-shanghai</p>
         */
        @NameInMap("networklink")
        public String networklink;

        /**
         * <p>The average outbound bandwidth within the query range, in bit/s.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000</p>
         */
        @NameInMap("outAvg")
        public String outAvg;

        public static GetMmsNetworkBandwidthResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetMmsNetworkBandwidthResponseBodyData self = new GetMmsNetworkBandwidthResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetMmsNetworkBandwidthResponseBodyData setDetail(java.util.List<GetMmsNetworkBandwidthResponseBodyDataDetail> detail) {
            this.detail = detail;
            return this;
        }
        public java.util.List<GetMmsNetworkBandwidthResponseBodyDataDetail> getDetail() {
            return this.detail;
        }

        public GetMmsNetworkBandwidthResponseBodyData setInAvg(String inAvg) {
            this.inAvg = inAvg;
            return this;
        }
        public String getInAvg() {
            return this.inAvg;
        }

        public GetMmsNetworkBandwidthResponseBodyData setMaxBandwidth(Double maxBandwidth) {
            this.maxBandwidth = maxBandwidth;
            return this;
        }
        public Double getMaxBandwidth() {
            return this.maxBandwidth;
        }

        public GetMmsNetworkBandwidthResponseBodyData setNetworklink(String networklink) {
            this.networklink = networklink;
            return this;
        }
        public String getNetworklink() {
            return this.networklink;
        }

        public GetMmsNetworkBandwidthResponseBodyData setOutAvg(String outAvg) {
            this.outAvg = outAvg;
            return this;
        }
        public String getOutAvg() {
            return this.outAvg;
        }

    }

}
