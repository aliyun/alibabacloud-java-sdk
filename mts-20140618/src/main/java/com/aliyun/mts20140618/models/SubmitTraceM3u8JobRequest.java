// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class SubmitTraceM3u8JobRequest extends TeaModel {
    /**
     * <p>The URI of the key server.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://cipher.abc.com">https://cipher.abc.com</a></p>
     */
    @NameInMap("KeyUri")
    public String keyUri;

    /**
     * <p>The media ID of the processed AB stream. You can obtain it from the response parameters of the operation for submitting a video tracing watermark AB stream.</p>
     * 
     * <strong>example:</strong>
     * <p>437bd2b516ffda105d07b12a9a82****</p>
     */
    @NameInMap("MediaId")
    public String mediaId;

    /**
     * <p>The OSS output URL for the M3U8 file.</p>
     * <blockquote>
     * <p>The region of the OSS bucket must be the same as the region of the current MPS service.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Bucket&quot;:&quot;exampleBucket&quot;,&quot;Location&quot;:&quot;oss-cn-shanghai&quot;,&quot;Object&quot;:&quot;out.m3u8&quot;}</p>
     */
    @NameInMap("Output")
    public String output;

    /**
     * <p>The watermark job parameters, in JSON string format. The following parameters are supported:</p>
     * <ul>
     * <li><p>m3u8Type: the algorithm type. Default value: v1.</p>
     * <ul>
     * <li><p>v1: generates an M3U8 file with absolute paths, which can be played directly. The signature authentication is valid for 24 hours. After it expires, you must resubmit the job to obtain the M3U8 file.</p>
     * </li>
     * <li><p>v2: generates an M3U8 file with relative paths, which must be placed in the same path as the TS files.</p>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;m3u8Type&quot;:&quot;v1&quot;}</p>
     */
    @NameInMap("Params")
    public String params;

    /**
     * <p>The tracing watermark information.</p>
     * 
     * <strong>example:</strong>
     * <p>Today Monday</p>
     */
    @NameInMap("Trace")
    public String trace;

    public static SubmitTraceM3u8JobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitTraceM3u8JobRequest self = new SubmitTraceM3u8JobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitTraceM3u8JobRequest setKeyUri(String keyUri) {
        this.keyUri = keyUri;
        return this;
    }
    public String getKeyUri() {
        return this.keyUri;
    }

    public SubmitTraceM3u8JobRequest setMediaId(String mediaId) {
        this.mediaId = mediaId;
        return this;
    }
    public String getMediaId() {
        return this.mediaId;
    }

    public SubmitTraceM3u8JobRequest setOutput(String output) {
        this.output = output;
        return this;
    }
    public String getOutput() {
        return this.output;
    }

    public SubmitTraceM3u8JobRequest setParams(String params) {
        this.params = params;
        return this;
    }
    public String getParams() {
        return this.params;
    }

    public SubmitTraceM3u8JobRequest setTrace(String trace) {
        this.trace = trace;
        return this;
    }
    public String getTrace() {
        return this.trace;
    }

}
