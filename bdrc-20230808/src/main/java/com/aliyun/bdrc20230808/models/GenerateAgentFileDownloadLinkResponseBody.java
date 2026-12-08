// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class GenerateAgentFileDownloadLinkResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public GenerateAgentFileDownloadLinkResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>700683DE-***-7DF9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GenerateAgentFileDownloadLinkResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GenerateAgentFileDownloadLinkResponseBody self = new GenerateAgentFileDownloadLinkResponseBody();
        return TeaModel.build(map, self);
    }

    public GenerateAgentFileDownloadLinkResponseBody setData(GenerateAgentFileDownloadLinkResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GenerateAgentFileDownloadLinkResponseBodyData getData() {
        return this.data;
    }

    public GenerateAgentFileDownloadLinkResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GenerateAgentFileDownloadLinkResponseBodyData extends TeaModel {
        /**
         * <p>The temporary download URL of the file.</p>
         */
        @NameInMap("Url")
        public String url;

        public static GenerateAgentFileDownloadLinkResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GenerateAgentFileDownloadLinkResponseBodyData self = new GenerateAgentFileDownloadLinkResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GenerateAgentFileDownloadLinkResponseBodyData setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

}
