// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class PipelineOssSource extends TeaModel {
    /**
     * <p>The OSS data format. LeRobot identifies the data version from meta/info.json and supports v2.1 in the initial release. MCAP imports exact objects or directories.</p>
     * 
     * <strong>example:</strong>
     * <p>lerobot</p>
     */
    @NameInMap("format")
    public String format;

    /**
     * <p>Optional. If omitted or set to {}, the default configurations are used.</p>
     * <p>The following example shows the structure of mcap_mapping, where the key is the camera view and the value is the MCAP topic path.</p>
     * <pre><code class="language-json">{
     *   &quot;formatOptions&quot;: {
     *     &quot;mcap_mapping&quot;: {
     *       &quot;video_camera_right&quot;: &quot;/example/camera/right&quot;,
     *       &quot;video_camera_left&quot;: &quot;/example/camera/left&quot;,
     *       &quot;video_camera_head&quot;: &quot;/example/camera/head&quot;
     *     }
     *   }
     * }
     * </code></pre>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("formatOptions")
    public java.util.Map<String, ?> formatOptions;

    /**
     * <p>The region where the OSS bucket is located.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The ARN of the RAM role used to access OSS. The role must belong to the current authenticated account and have the required OSS access permissions for the target data.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:role/oss-reader</p>
     */
    @NameInMap("roleArn")
    public String roleArn;

    /**
     * <p>The OSS URI in the format of oss://<bucket>/<path>. LeRobot accepts package directories or parent directories, and the batch scope includes direct candidate packages in the first batch of OSS list results. MCAP accepts exact object keys ending with .mcap or directories ending with /, where directories match only direct .mcap objects.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://example-bucket/robot-datasets/example/</p>
     */
    @NameInMap("uri")
    public String uri;

    public static PipelineOssSource build(java.util.Map<String, ?> map) throws Exception {
        PipelineOssSource self = new PipelineOssSource();
        return TeaModel.build(map, self);
    }

    public PipelineOssSource setFormat(String format) {
        this.format = format;
        return this;
    }
    public String getFormat() {
        return this.format;
    }

    public PipelineOssSource setFormatOptions(java.util.Map<String, ?> formatOptions) {
        this.formatOptions = formatOptions;
        return this;
    }
    public java.util.Map<String, ?> getFormatOptions() {
        return this.formatOptions;
    }

    public PipelineOssSource setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public PipelineOssSource setRoleArn(String roleArn) {
        this.roleArn = roleArn;
        return this;
    }
    public String getRoleArn() {
        return this.roleArn;
    }

    public PipelineOssSource setUri(String uri) {
        this.uri = uri;
        return this;
    }
    public String getUri() {
        return this.uri;
    }

}
