// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GymAsset extends TeaModel {
    /**
     * <p>The asset ID in the snapshot.</p>
     * 
     * <strong>example:</strong>
     * <p>prompt-system</p>
     */
    @NameInMap("assetId")
    public String assetId;

    /**
     * <p>Indicates whether the asset is available.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("available")
    public Boolean available;

    /**
     * <p>The size of the asset, in bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("byteSize")
    public Long byteSize;

    /**
     * <p>Indicates whether the asset content can be previewed in the current response.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("canPreview")
    public Boolean canPreview;

    /**
     * <p>The snapshot content, which is omitted when preview is unavailable or the return budget is exceeded.</p>
     * 
     * <strong>example:</strong>
     * <p>Please answer the user&quot;s question</p>
     */
    @NameInMap("content")
    public String content;

    /**
     * <p>The SHA-256 digest of the asset content.</p>
     * 
     * <strong>example:</strong>
     * <p>0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("digest")
    public String digest;

    /**
     * <p>The asset name.</p>
     * 
     * <strong>example:</strong>
     * <p>system.md</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The reason why the asset cannot be selected.</p>
     * 
     * <strong>example:</strong>
     * <p>The file is too large</p>
     */
    @NameInMap("reason")
    public String reason;

    /**
     * <p>The relative path of the asset in the snapshot.</p>
     * 
     * <strong>example:</strong>
     * <p>prompts/system.md</p>
     */
    @NameInMap("relativePath")
    public String relativePath;

    /**
     * <p>Indicates whether the asset can be selected as an optimization target.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("selectable")
    public Boolean selectable;

    /**
     * <p>The optimization target identifier, preferring the asset relative path.</p>
     * 
     * <strong>example:</strong>
     * <p>prompts/system.md</p>
     */
    @NameInMap("targetId")
    public String targetId;

    /**
     * <p>The skill version, applicable only to skill assets.</p>
     * 
     * <strong>example:</strong>
     * <p>1.0.0</p>
     */
    @NameInMap("version")
    public String version;

    public static GymAsset build(java.util.Map<String, ?> map) throws Exception {
        GymAsset self = new GymAsset();
        return TeaModel.build(map, self);
    }

    public GymAsset setAssetId(String assetId) {
        this.assetId = assetId;
        return this;
    }
    public String getAssetId() {
        return this.assetId;
    }

    public GymAsset setAvailable(Boolean available) {
        this.available = available;
        return this;
    }
    public Boolean getAvailable() {
        return this.available;
    }

    public GymAsset setByteSize(Long byteSize) {
        this.byteSize = byteSize;
        return this;
    }
    public Long getByteSize() {
        return this.byteSize;
    }

    public GymAsset setCanPreview(Boolean canPreview) {
        this.canPreview = canPreview;
        return this;
    }
    public Boolean getCanPreview() {
        return this.canPreview;
    }

    public GymAsset setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public GymAsset setDigest(String digest) {
        this.digest = digest;
        return this;
    }
    public String getDigest() {
        return this.digest;
    }

    public GymAsset setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public GymAsset setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

    public GymAsset setRelativePath(String relativePath) {
        this.relativePath = relativePath;
        return this;
    }
    public String getRelativePath() {
        return this.relativePath;
    }

    public GymAsset setSelectable(Boolean selectable) {
        this.selectable = selectable;
        return this;
    }
    public Boolean getSelectable() {
        return this.selectable;
    }

    public GymAsset setTargetId(String targetId) {
        this.targetId = targetId;
        return this;
    }
    public String getTargetId() {
        return this.targetId;
    }

    public GymAsset setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

}
