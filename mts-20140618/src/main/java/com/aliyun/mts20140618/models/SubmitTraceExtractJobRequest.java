// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class SubmitTraceExtractJobRequest extends TeaModel {
    /**
     * <p>The callback URL for job results. Only HTTP URLs are supported.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://example.com/callback">http://example.com/callback</a></p>
     */
    @NameInMap("CallBack")
    public String callBack;

    /**
     * <p>The OSS address of the input file for trace watermark extraction.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Bucket&quot;:&quot;example&quot;,&quot;Location&quot;:&quot;oss-cn-shanghai&quot;,&quot;Object&quot;:&quot;example.mp4&quot;}</p>
     */
    @NameInMap("Input")
    public String input;

    /**
     * <p>Parameters for the extraction job, specified as a JSON string. The following parameter is supported:</p>
     * <ul>
     * <li><p>m3u8Type: The algorithm type. Default: v1.</p>
     * <ul>
     * <li><p>v1: Extracts an M3U8 file with an absolute path.</p>
     * </li>
     * <li><p>v2: Extracts an M3U8 file with a relative path.</p>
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
     * <p>A publicly accessible URL of the video file. If specified, this URL is used as the job input and takes precedence over the Input parameter.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.example.com/video/test.mp4">http://www.example.com/video/test.mp4</a></p>
     */
    @NameInMap("Url")
    public String url;

    /**
     * <p>User-defined data. Maximum length: 1,024 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("UserData")
    public String userData;

    public static SubmitTraceExtractJobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitTraceExtractJobRequest self = new SubmitTraceExtractJobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitTraceExtractJobRequest setCallBack(String callBack) {
        this.callBack = callBack;
        return this;
    }
    public String getCallBack() {
        return this.callBack;
    }

    public SubmitTraceExtractJobRequest setInput(String input) {
        this.input = input;
        return this;
    }
    public String getInput() {
        return this.input;
    }

    public SubmitTraceExtractJobRequest setParams(String params) {
        this.params = params;
        return this;
    }
    public String getParams() {
        return this.params;
    }

    public SubmitTraceExtractJobRequest setUrl(String url) {
        this.url = url;
        return this;
    }
    public String getUrl() {
        return this.url;
    }

    public SubmitTraceExtractJobRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

}
