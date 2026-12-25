// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetChunkMediaUrlRequest extends TeaModel {
    /**
     * <p>The media access token. Pass the mediaToken returned during chunk retrieval or query exactly as it is. Pass only one non-empty value with a maximum length of 512 characters. The token is valid for 15 minutes. After it expires, retrieve or query the chunk again. Do not pass the chunkToken used for editing chunks.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ev1.asset-example.1.1797387240.****</p>
     */
    @NameInMap("mediaToken")
    public String mediaToken;

    /**
     * <p>The media format to download. This parameter is optional. If specified, only one uppercase value is allowed.</p>
     * <ul>
     * <li><code>IMAGE</code>: Applicable to image chunks. Returns an image by default.</li>
     * <li><code>CLIP</code>: Applicable to audio and video chunks. Returns an audio or video clip by default.</li>
     * <li><code>FRAME</code>: Applicable only to video chunks with representative frames. Returns a representative frame image, which may not correspond to the exact timestamp of the search hit.</li>
     * </ul>
     * <p>If the specified media format does not match the chunk type, or if no representative frame is available for the video clip when <code>FRAME</code> is requested, the operation returns <code>404 Resource.NotFound</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>FRAME</p>
     */
    @NameInMap("mediaVariant")
    public String mediaVariant;

    public static GetChunkMediaUrlRequest build(java.util.Map<String, ?> map) throws Exception {
        GetChunkMediaUrlRequest self = new GetChunkMediaUrlRequest();
        return TeaModel.build(map, self);
    }

    public GetChunkMediaUrlRequest setMediaToken(String mediaToken) {
        this.mediaToken = mediaToken;
        return this;
    }
    public String getMediaToken() {
        return this.mediaToken;
    }

    public GetChunkMediaUrlRequest setMediaVariant(String mediaVariant) {
        this.mediaVariant = mediaVariant;
        return this;
    }
    public String getMediaVariant() {
        return this.mediaVariant;
    }

}
