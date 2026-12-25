// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class GetGlobalConfigResponseBody extends TeaModel {
    /**
     * <p>The queried global configuration.</p>
     */
    @NameInMap("GlobalConfig")
    public GetGlobalConfigResponseBodyGlobalConfig globalConfig;

    /**
     * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>4A15D31E-B38B-5F7F-8DC0-1C74408875AA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetGlobalConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetGlobalConfigResponseBody self = new GetGlobalConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public GetGlobalConfigResponseBody setGlobalConfig(GetGlobalConfigResponseBodyGlobalConfig globalConfig) {
        this.globalConfig = globalConfig;
        return this;
    }
    public GetGlobalConfigResponseBodyGlobalConfig getGlobalConfig() {
        return this.globalConfig;
    }

    public GetGlobalConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetGlobalConfigResponseBodyGlobalConfig extends TeaModel {
        /**
         * <p>The name of the configuration item queried in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>observability_config</p>
         */
        @NameInMap("GlobalConfigName")
        public String globalConfigName;

        /**
         * <p>The value of the configuration item. The observability configuration is returned as a JSON object string. This value may be empty if the configuration item does not have a corresponding value.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;observabilityEnabled&quot;:true,&quot;healthObservabilityEnabled&quot;:true,&quot;meteringObservabilityEnabled&quot;:false,&quot;observabilityTtl&quot;:30,&quot;observabilityLang&quot;:&quot;zh&quot;,&quot;observabilityRegionId&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        @NameInMap("GlobalConfigValue")
        public String globalConfigValue;

        public static GetGlobalConfigResponseBodyGlobalConfig build(java.util.Map<String, ?> map) throws Exception {
            GetGlobalConfigResponseBodyGlobalConfig self = new GetGlobalConfigResponseBodyGlobalConfig();
            return TeaModel.build(map, self);
        }

        public GetGlobalConfigResponseBodyGlobalConfig setGlobalConfigName(String globalConfigName) {
            this.globalConfigName = globalConfigName;
            return this;
        }
        public String getGlobalConfigName() {
            return this.globalConfigName;
        }

        public GetGlobalConfigResponseBodyGlobalConfig setGlobalConfigValue(String globalConfigValue) {
            this.globalConfigValue = globalConfigValue;
            return this;
        }
        public String getGlobalConfigValue() {
            return this.globalConfigValue;
        }

    }

}
