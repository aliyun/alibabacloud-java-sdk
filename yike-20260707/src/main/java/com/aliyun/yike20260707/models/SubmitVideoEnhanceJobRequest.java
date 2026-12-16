// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitVideoEnhanceJobRequest extends TeaModel {
    /**
     * <p>The height of the output resolution in pixels. Valid values: 240 to 1920. This parameter must be used together with Width and cannot be specified together with TargetShortEdge.</p>
     * 
     * <strong>example:</strong>
     * <p>1080</p>
     */
    @NameInMap("Height")
    public Integer height;

    /**
     * <p>The input video configuration. The value is a JSON string that contains the following fields:</p>
     * <ul>
     * <li>Type: the input type. Valid values: <code>OSS</code> (an OSS storage path) and <code>Media</code> (a media asset ID).</li>
     * <li>Media: the OSS path or media asset ID.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Type&quot;:&quot;OSS&quot;,&quot;Media&quot;:&quot;oss://bucket/path.mp4&quot;} 
     * {&quot;Type&quot;:&quot;Media&quot;,&quot;Media&quot;:&quot;<Media asset ID>&quot;}</p>
     */
    @NameInMap("Input")
    public String input;

    /**
     * <p>The job parameters. The value is a JSON string that contains the following fields:</p>
     * <ul>
     * <li>OutputFormat: the output format. Valid values: <code>mp4</code> and <code>mov</code>.</li>
     * <li>EncodeParams: the encoding parameters. This is an object that contains the following fields: Codec (the codec, valid values: <code>H264</code> and <code>H265</code>) and Bitrate (the target bitrate in Mbit/s, valid values: 1 to 100).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{ &quot;EncodeParams&quot;: {&quot;Codec&quot;: &quot;H265&quot;,&quot;Bitrate&quot;: 5 },&quot;OutputFormat&quot;:&quot;mov“}</p>
     */
    @NameInMap("JobParams")
    public String jobParams;

    /**
     * <p>The enhancement model. Set the value to <code>WonderVSR-Pro</code>, which is the proprietary generative enhancement model of Wanjing Yike.</p>
     * 
     * <strong>example:</strong>
     * <p>WonderVSR-Pro</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>The name of the task.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The output configuration. The value is a JSON string that contains the following fields:</p>
     * <ul>
     * <li>Type: the output type, which specifies the storage destination for the generated result. Valid values: <code>Auto</code> (automatically registers the result as a media asset in Wanjing Yike) and <code>OSS</code> (a custom Alibaba Cloud OSS path).</li>
     * <li>Media: the OSS path. This field is required when Type is set to <code>OSS</code>.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Type&quot;:&quot;Auto&quot;} 
     * {&quot;Type&quot;:&quot;OSS&quot;,&quot;Media&quot;:&quot;oss://bucket/path.mp4&quot;}</p>
     */
    @NameInMap("Output")
    public String output;

    /**
     * <p>The target short edge of the resolution. Valid values: <code>720</code> and <code>1080</code>.</p>
     * <blockquote>
     * <p>This parameter is required if Width and Height are not specified. In this case, the system automatically calculates the output Width and Height based on the aspect ratio of the input video.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>720</p>
     */
    @NameInMap("TargetShortEdge")
    public Integer targetShortEdge;

    /**
     * <p>The custom user data. The value is a JSON string that is returned as-is in the callback result.
     * The system reserves the NotifyAddress field, which specifies the callback URL. The system sends a callback request to this URL after the task is completed.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;NotifyAddress&quot;: &quot;<a href="http://xxx.callback.url%22%7D">http://xxx.callback.url&quot;}</a></p>
     */
    @NameInMap("UserData")
    public String userData;

    /**
     * <p>The width of the output resolution in pixels. Valid values: 240 to 1920. This parameter must be used together with Height and cannot be specified together with TargetShortEdge.</p>
     * 
     * <strong>example:</strong>
     * <p>1920</p>
     */
    @NameInMap("Width")
    public Integer width;

    public static SubmitVideoEnhanceJobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitVideoEnhanceJobRequest self = new SubmitVideoEnhanceJobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitVideoEnhanceJobRequest setHeight(Integer height) {
        this.height = height;
        return this;
    }
    public Integer getHeight() {
        return this.height;
    }

    public SubmitVideoEnhanceJobRequest setInput(String input) {
        this.input = input;
        return this;
    }
    public String getInput() {
        return this.input;
    }

    public SubmitVideoEnhanceJobRequest setJobParams(String jobParams) {
        this.jobParams = jobParams;
        return this;
    }
    public String getJobParams() {
        return this.jobParams;
    }

    public SubmitVideoEnhanceJobRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public SubmitVideoEnhanceJobRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public SubmitVideoEnhanceJobRequest setOutput(String output) {
        this.output = output;
        return this;
    }
    public String getOutput() {
        return this.output;
    }

    public SubmitVideoEnhanceJobRequest setTargetShortEdge(Integer targetShortEdge) {
        this.targetShortEdge = targetShortEdge;
        return this;
    }
    public Integer getTargetShortEdge() {
        return this.targetShortEdge;
    }

    public SubmitVideoEnhanceJobRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

    public SubmitVideoEnhanceJobRequest setWidth(Integer width) {
        this.width = width;
        return this;
    }
    public Integer getWidth() {
        return this.width;
    }

}
