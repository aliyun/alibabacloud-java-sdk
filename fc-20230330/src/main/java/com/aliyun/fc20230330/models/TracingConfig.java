// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class TracingConfig extends TeaModel {
    /**
     * <p>The tracing parameters. The parameter is a map[string]string, where the key is &quot;endpoint&quot; and the value is your Tracing Analysis internal network endpoint. Example: endpoint: <a href="http://tracing-analysis-dc-hz.aliyuncs.com/adapt_xxx/api/otlp/traces">http://tracing-analysis-dc-hz.aliyuncs.com/adapt_xxx/api/otlp/traces</a>.</p>
     */
    @NameInMap("params")
    public java.util.Map<String, String> params;

    /**
     * <p>The Tracing Analysis protocol type. Currently, only Jaeger is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>Jaeger</p>
     */
    @NameInMap("type")
    public String type;

    public static TracingConfig build(java.util.Map<String, ?> map) throws Exception {
        TracingConfig self = new TracingConfig();
        return TeaModel.build(map, self);
    }

    public TracingConfig setParams(java.util.Map<String, String> params) {
        this.params = params;
        return this;
    }
    public java.util.Map<String, String> getParams() {
        return this.params;
    }

    public TracingConfig setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
