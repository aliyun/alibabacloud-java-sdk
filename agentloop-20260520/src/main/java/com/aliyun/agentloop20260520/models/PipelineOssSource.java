// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class PipelineOssSource extends TeaModel {
    /**
     * <p>The OSS data format. <code>media</code> represents audio and video, and <code>mcap</code> represents MCAP. Each file generates one record. <code>lerobot</code> represents LeRobot. Each episode generates one record. The server identifies v2.1 or v3.0 based on <code>codebase_version</code> in <code>meta/info.json</code> and supports mixed import of both versions.</p>
     * 
     * <strong>example:</strong>
     * <p>lerobot</p>
     */
    @NameInMap("format")
    public String format;

    /**
     * <p>Optional. All formats currently use the default import rules. Omit <code>formatOptions</code> or pass an empty object <code>{}</code>. Passing a non-empty object or other JSON type returns a parameter error. Query pipelines omit empty configurations.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("formatOptions")
    public java.util.Map<String, ?> formatOptions;

    /**
     * <p>The region where the OSS bucket resides.</p>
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
     * <p>The OSS address in the format <code>oss://&lt;bucket&gt;/&lt;path&gt;</code>.</p>
     * <ul>
     * <li><code>media</code> and <code>mcap</code> support a single file or a directory ending with <code>/</code>. Directories match only files at the current level and do not recursively scan subdirectories. Audio and video addresses must not contain <code>?</code> or <code>#</code>. File extensions are case-insensitive. MCAP file names must end with lowercase <code>.mcap</code>.</li>
     * <li><code>lerobot</code> supports a single dataset package directory or a parent directory. When a parent directory is specified, only dataset packages in its immediate subdirectories are checked.</li>
     * </ul>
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
