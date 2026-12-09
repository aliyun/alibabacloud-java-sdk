// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.elasticsearch20170613.models;

import com.aliyun.tea.*;

public class PluginAnalysisRequest extends TeaModel {
    /**
     * <p>The request body parameters.</p>
     * <pre><code class="language-json">[
     *   {
     *     &quot;name&quot;: &quot;plugin_name.zip&quot;,// plugin name
     *     &quot;ossObject&quot;: {
     *       &quot;bucketName&quot;: &quot;bucketName&quot;,// OSS bucket name
     *       &quot;key&quot;: &quot;my_plugin_dir/plugin_name.zip&quot; // OSS file name 
     *     }
     *   }
     * ]
     * </code></pre>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;name&quot;: &quot;plugin_name.zip&quot;,// plugin name
     *     &quot;ossObject&quot;: {
     *       &quot;bucketName&quot;: &quot;bucketName&quot;,// oss bucket name
     *       &quot;key&quot;: &quot;my_plugin_dir/plugin_name.zip&quot; // oss file name 
     *     }
     *   }</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>Specifies whether to perform a pre-upgrade check. Valid values:</p>
     * <ul>
     * <li>true: Perform the check only.</li>
     * <li>false: Upload the plugin directly.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("dryRun")
    public String dryRun;

    public static PluginAnalysisRequest build(java.util.Map<String, ?> map) throws Exception {
        PluginAnalysisRequest self = new PluginAnalysisRequest();
        return TeaModel.build(map, self);
    }

    public PluginAnalysisRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public PluginAnalysisRequest setDryRun(String dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public String getDryRun() {
        return this.dryRun;
    }

}
