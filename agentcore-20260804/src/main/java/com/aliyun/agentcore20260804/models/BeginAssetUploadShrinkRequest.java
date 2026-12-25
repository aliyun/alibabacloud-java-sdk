// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class BeginAssetUploadShrinkRequest extends TeaModel {
    /**
     * <p>新建资产或为已有资产申请上传地址。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    /**
     * <p>可选的幂等标识，最长 128 个字符，不能仅包含空白。仅对该资产最近一次上传请求有效。以相同标识重试时，请保持所有参数一致，否则返回 409。再次发起上传会替换前一次标识。</p>
     * 
     * <strong>example:</strong>
     * <p>asset-upload-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static BeginAssetUploadShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        BeginAssetUploadShrinkRequest self = new BeginAssetUploadShrinkRequest();
        return TeaModel.build(map, self);
    }

    public BeginAssetUploadShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

    public BeginAssetUploadShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

}
