// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class DataToolSpecToolsMetaValue extends TeaModel {
    /**
     * <p>Specifies whether the tool is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Enabled")
    public Boolean enabled;

    /**
     * <p>The protocol conversion template configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;http&quot;: {&quot;requestTemplate&quot;: {&quot;url&quot;: &quot;<a href="https://api.example.com/endpoint/%7B%7B.args.NewArg1%7D%7D">https://api.example.com/endpoint/{{.args.NewArg1}}</a>&quot;, &quot;method&quot;: &quot;GET&quot;, &quot;headers&quot;: [{&quot;key&quot;: &quot;Authorization&quot;, &quot;value&quot;: &quot;Bearer {{.security.token}}&quot;}]}, &quot;responseTemplate&quot;: {&quot;body&quot;: &quot;{{.}}&quot;}, &quot;argsPosition&quot;: {&quot;NewArg1&quot;: &quot;path&quot;}}}</p>
     */
    @NameInMap("Templates")
    public java.util.Map<String, ?> templates;

    public static DataToolSpecToolsMetaValue build(java.util.Map<String, ?> map) throws Exception {
        DataToolSpecToolsMetaValue self = new DataToolSpecToolsMetaValue();
        return TeaModel.build(map, self);
    }

    public DataToolSpecToolsMetaValue setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public DataToolSpecToolsMetaValue setTemplates(java.util.Map<String, ?> templates) {
        this.templates = templates;
        return this;
    }
    public java.util.Map<String, ?> getTemplates() {
        return this.templates;
    }

}
