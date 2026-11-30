// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class SubmitVideoAutoFlipJobRequest extends TeaModel {
    /**
     * <p>幂等提交键；同一次逻辑请求重试保持不变，新请求换新值。具体必填性见本行。</p>
     * 
     * <strong>example:</strong>
     * <p>video-order-0001</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>源视频媒资 ID。必须是当前调用身份可访问的、状态 Normal 的视频；文件大小大于 0 且不超过当前媒资大小上限（文档为 5 GiB）。不接受 URL。不能为空白或含控制字符。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12f4b480d91a71f1bf8af6e7e57a6002</p>
     */
    @NameInMap("MediaId")
    public String mediaId;

    /**
     * <p>输出视频高度（像素），必填正整数；无默认值。不限于竖屏或 9:16 比例。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>720</p>
     */
    @NameInMap("OutputHeight")
    public Integer outputHeight;

    /**
     * <p>输出视频宽度（像素），必填正整数；无默认值。比例和实际处理能力由下游决定。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>640</p>
     */
    @NameInMap("OutputWidth")
    public Integer outputWidth;

    /**
     * <p>可选 JSON 对象字符串，最大 8192 字符，保存并在任务查询中回传；不能传非空 NotifyAddress（不支持回调）。</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;BizOrderId&quot;:&quot;order-0001&quot;}</p>
     */
    @NameInMap("UserData")
    public String userData;

    public static SubmitVideoAutoFlipJobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitVideoAutoFlipJobRequest self = new SubmitVideoAutoFlipJobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitVideoAutoFlipJobRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public SubmitVideoAutoFlipJobRequest setMediaId(String mediaId) {
        this.mediaId = mediaId;
        return this;
    }
    public String getMediaId() {
        return this.mediaId;
    }

    public SubmitVideoAutoFlipJobRequest setOutputHeight(Integer outputHeight) {
        this.outputHeight = outputHeight;
        return this;
    }
    public Integer getOutputHeight() {
        return this.outputHeight;
    }

    public SubmitVideoAutoFlipJobRequest setOutputWidth(Integer outputWidth) {
        this.outputWidth = outputWidth;
        return this;
    }
    public Integer getOutputWidth() {
        return this.outputWidth;
    }

    public SubmitVideoAutoFlipJobRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

}
