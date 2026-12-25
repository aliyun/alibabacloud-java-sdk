// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeSiteMonitorExecutionPackageResponseBody extends TeaModel {
    /**
     * <p>The data returned for the packet capture query, which includes a list of download links for the packet capture files.</p>
     */
    @NameInMap("Data")
    public DescribeSiteMonitorExecutionPackageResponseBodyData data;

    /**
     * <p>The ID of the request, which is used to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A701C2B3-945D-472A-93CB-5EF617D890AB</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the API request was processed successfully. A value of true indicates success, and a value of false indicates failure. The download links for the packet capture files are returned in Data.Urls.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeSiteMonitorExecutionPackageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSiteMonitorExecutionPackageResponseBody self = new DescribeSiteMonitorExecutionPackageResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSiteMonitorExecutionPackageResponseBody setData(DescribeSiteMonitorExecutionPackageResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DescribeSiteMonitorExecutionPackageResponseBodyData getData() {
        return this.data;
    }

    public DescribeSiteMonitorExecutionPackageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSiteMonitorExecutionPackageResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DescribeSiteMonitorExecutionPackageResponseBodyDataUrls extends TeaModel {
        /**
         * <p>The download link for the packet capture file.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://packet-download.docs.example.com/site-monitor/execution.pcap">https://packet-download.docs.example.com/site-monitor/execution.pcap</a></p>
         */
        @NameInMap("Url")
        public String url;

        public static DescribeSiteMonitorExecutionPackageResponseBodyDataUrls build(java.util.Map<String, ?> map) throws Exception {
            DescribeSiteMonitorExecutionPackageResponseBodyDataUrls self = new DescribeSiteMonitorExecutionPackageResponseBodyDataUrls();
            return TeaModel.build(map, self);
        }

        public DescribeSiteMonitorExecutionPackageResponseBodyDataUrls setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class DescribeSiteMonitorExecutionPackageResponseBodyData extends TeaModel {
        /**
         * <p>The list of download links for the packet capture files.</p>
         */
        @NameInMap("Urls")
        public java.util.List<DescribeSiteMonitorExecutionPackageResponseBodyDataUrls> urls;

        public static DescribeSiteMonitorExecutionPackageResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeSiteMonitorExecutionPackageResponseBodyData self = new DescribeSiteMonitorExecutionPackageResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeSiteMonitorExecutionPackageResponseBodyData setUrls(java.util.List<DescribeSiteMonitorExecutionPackageResponseBodyDataUrls> urls) {
            this.urls = urls;
            return this;
        }
        public java.util.List<DescribeSiteMonitorExecutionPackageResponseBodyDataUrls> getUrls() {
            return this.urls;
        }

    }

}
