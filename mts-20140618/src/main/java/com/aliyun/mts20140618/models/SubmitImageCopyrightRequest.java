// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class SubmitImageCopyrightRequest extends TeaModel {
    /**
     * <p>The watermark information.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>T-Head Semiconductor</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The OSS output path for the watermarked image.</p>
     * <blockquote>
     * <p>The region of the OSS bucket must be the same as the region of MPS.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Bucket&quot;:&quot;abc-test&quot;,&quot;Location&quot;:&quot;oss-cn-shanghai&quot;,&quot;Object&quot;:&quot;out.jpeg&quot;}</p>
     */
    @NameInMap("Output")
    public String output;

    /**
     * <p>The watermark parameters. Metric description:</p>
     * <ul>
     * <li>width: the width of the output image.</li>
     * <li>height: the height of the output image.</li>
     * <li>afa: the transparent value of the watermark image. Valid values: 0 to 255.</li>
     * <li>type: the watermark type. Valid values: 0 (Algorithm 0, applicable to game rendering) and 1 (Algorithm 1, applicable to general app rendering).</li>
     * <li>version: the watermark version. Only 0 is supported.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;width&quot;:2999, &quot;height&quot;:2999, &quot;afa&quot;: 3, &quot;type&quot;:1, &quot;version&quot;:0}</p>
     */
    @NameInMap("Params")
    public String params;

    public static SubmitImageCopyrightRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitImageCopyrightRequest self = new SubmitImageCopyrightRequest();
        return TeaModel.build(map, self);
    }

    public SubmitImageCopyrightRequest setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SubmitImageCopyrightRequest setOutput(String output) {
        this.output = output;
        return this;
    }
    public String getOutput() {
        return this.output;
    }

    public SubmitImageCopyrightRequest setParams(String params) {
        this.params = params;
        return this;
    }
    public String getParams() {
        return this.params;
    }

}
