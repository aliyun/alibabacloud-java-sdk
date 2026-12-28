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
     * <p>The media variant to download. This parameter is optional. If specified, only one uppercase value is allowed.</p>
     * <ul>
     * <li>IMAGE: Applies to image chunks and returns an image by default.</li>
     * <li>CLIP: Applies to audio and video chunks and returns an audio or video clip by default.</li>
     * <li>FRAME: Applies only to video chunks with representative frames and returns a representative frame image. The image may not correspond to the exact time point matched in the search.</li>
     * </ul>
     * <p>If the specified media variant does not match the chunk type, or if a video clip has no available representative frame when FRAME is requested, the operation returns 404 Resource.NotFound.</p>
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
