// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class GetRemoteConfigResponseBody extends TeaModel {
    /**
     * <p>The resource type, query conditions, and query results.</p>
     */
    @NameInMap("RemoteConfig")
    public GetRemoteConfigResponseBodyRemoteConfig remoteConfig;

    /**
     * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>4A15D31E-B38B-5F7F-8DC0-1C74408875AA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetRemoteConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetRemoteConfigResponseBody self = new GetRemoteConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public GetRemoteConfigResponseBody setRemoteConfig(GetRemoteConfigResponseBodyRemoteConfig remoteConfig) {
        this.remoteConfig = remoteConfig;
        return this;
    }
    public GetRemoteConfigResponseBodyRemoteConfig getRemoteConfig() {
        return this.remoteConfig;
    }

    public GetRemoteConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetRemoteConfigResponseBodyRemoteConfig extends TeaModel {
        /**
         * <p>The resource query conditions specified in the request, in the format of a JSON object string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;regionId&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        @NameInMap("RemoteConfigParameter")
        public String remoteConfigParameter;

        /**
         * <p>The JSON string of the query result. The content depends on the resource type. For example, when you query oss_buckets, an array of bucket names is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example-bucket-a&quot;,&quot;example-bucket-b&quot;]</p>
         */
        @NameInMap("RemoteConfigResult")
        public String remoteConfigResult;

        /**
         * <p>The type of resource queried in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>oss_buckets</p>
         */
        @NameInMap("RemoteConfigType")
        public String remoteConfigType;

        public static GetRemoteConfigResponseBodyRemoteConfig build(java.util.Map<String, ?> map) throws Exception {
            GetRemoteConfigResponseBodyRemoteConfig self = new GetRemoteConfigResponseBodyRemoteConfig();
            return TeaModel.build(map, self);
        }

        public GetRemoteConfigResponseBodyRemoteConfig setRemoteConfigParameter(String remoteConfigParameter) {
            this.remoteConfigParameter = remoteConfigParameter;
            return this;
        }
        public String getRemoteConfigParameter() {
            return this.remoteConfigParameter;
        }

        public GetRemoteConfigResponseBodyRemoteConfig setRemoteConfigResult(String remoteConfigResult) {
            this.remoteConfigResult = remoteConfigResult;
            return this;
        }
        public String getRemoteConfigResult() {
            return this.remoteConfigResult;
        }

        public GetRemoteConfigResponseBodyRemoteConfig setRemoteConfigType(String remoteConfigType) {
            this.remoteConfigType = remoteConfigType;
            return this;
        }
        public String getRemoteConfigType() {
            return this.remoteConfigType;
        }

    }

}
