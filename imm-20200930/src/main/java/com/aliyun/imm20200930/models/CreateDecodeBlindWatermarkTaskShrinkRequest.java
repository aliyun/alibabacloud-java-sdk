// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class CreateDecodeBlindWatermarkTaskShrinkRequest extends TeaModel {
    /**
     * <p>A parameter from the legacy DecodeBlindWatermark operation. The quality of the output image. Valid values: 70 to 100. Default value: 90.</p>
     * <p>A higher quality value results in a larger image size and better watermark extraction quality.</p>
     * 
     * <strong>example:</strong>
     * <p>90</p>
     */
    @NameInMap("ImageQuality")
    public Integer imageQuality;

    /**
     * <p>A parameter from the legacy DecodeBlindWatermark operation. The watermark algorithm model. Valid values: FFT, FFT_FULL, DWT, and DWT_IBG. Default value: FFT.</p>
     * <p>If this parameter is left empty, the new version is used. Otherwise, the legacy version is used.</p>
     * 
     * <strong>example:</strong>
     * <p>FFT</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>The message notification configuration. For more information, click Notification. For the format of asynchronous notification messages, see <a href="https://help.aliyun.com/document_detail/2743997.html">Asynchronous notification message format</a>.</p>
     */
    @NameInMap("Notification")
    public String notificationShrink;

    /**
     * <p>A parameter from the legacy DecodeBlindWatermark operation. The OSS URI of the image before the blind watermark is added.</p>
     * <p>You do not need to set this parameter when the Model parameter is set to DWT or DWT_IBG.</p>
     * <p>The OSS URL format is <code>oss://&lt;bucket&gt;/&lt;object&gt;</code>, where <code>&lt;bucket&gt;</code> is the name of the OSS bucket that resides in the same region as the current project, and <code>&lt;object&gt;</code> is the full path of the file including the file name extension.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://imm-test/testcases/watermarktestbefore.jpg</p>
     */
    @NameInMap("OriginalImageURI")
    public String originalImageURI;

    /**
     * <p>The name of the project. For more information, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</p>
     * <blockquote>
     * <p>Notice: The project name must be the same as the one used when adding the blind watermark (<a href="https://help.aliyun.com/document_detail/2743655.html">EncodeBlindWatermark</a>). Otherwise, the extraction fails.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>immtest</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    /**
     * <p>The OSS URL of the image.</p>
     * <p>The OSS URL format is <code>oss://&lt;bucket&gt;/&lt;object&gt;</code>, where <code>&lt;bucket&gt;</code> is the name of the OSS bucket that resides in the same region as the current project, and <code>&lt;object&gt;</code> is the full path of the file including the file name extension.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://target/sampleobject.jpg</p>
     */
    @NameInMap("SourceURI")
    public String sourceURI;

    /**
     * <p>The extraction level of the watermark, which controls the extraction precision. A higher level increases the processing time but improves the extraction quality. Valid values:</p>
     * <ul>
     * <li>low</li>
     * <li>medium</li>
     * <li>high</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>low</p>
     */
    @NameInMap("StrengthLevel")
    public String strengthLevel;

    /**
     * <p>A parameter from the legacy DecodeBlindWatermark operation. The OSS URI where the image is saved after the blind watermark is extracted.</p>
     * <p>The OSS URL format is <code>oss://&lt;bucket&gt;/&lt;object&gt;</code>, where <code>&lt;bucket&gt;</code> is the name of the OSS bucket that resides in the same region as the current project, and <code>&lt;object&gt;</code> is the full path of the file including the file name extension.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://target/targetobject.jpg</p>
     */
    @NameInMap("TargetURI")
    public String targetURI;

    /**
     * <p>The user-defined data. This data is returned in asynchronous message notifications to help you associate and process the notifications in your system. The maximum length is 2,048 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>test-data</p>
     */
    @NameInMap("UserData")
    public String userData;

    /**
     * <p>The type of the embedded watermark. Valid values:</p>
     * <ul>
     * <li>text</li>
     * </ul>
     * <p>Image watermarks are not supported. Therefore, you can only set this parameter to text.</p>
     * 
     * <strong>example:</strong>
     * <p>text</p>
     */
    @NameInMap("WatermarkType")
    public String watermarkType;

    public static CreateDecodeBlindWatermarkTaskShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDecodeBlindWatermarkTaskShrinkRequest self = new CreateDecodeBlindWatermarkTaskShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateDecodeBlindWatermarkTaskShrinkRequest setImageQuality(Integer imageQuality) {
        this.imageQuality = imageQuality;
        return this;
    }
    public Integer getImageQuality() {
        return this.imageQuality;
    }

    public CreateDecodeBlindWatermarkTaskShrinkRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public CreateDecodeBlindWatermarkTaskShrinkRequest setNotificationShrink(String notificationShrink) {
        this.notificationShrink = notificationShrink;
        return this;
    }
    public String getNotificationShrink() {
        return this.notificationShrink;
    }

    public CreateDecodeBlindWatermarkTaskShrinkRequest setOriginalImageURI(String originalImageURI) {
        this.originalImageURI = originalImageURI;
        return this;
    }
    public String getOriginalImageURI() {
        return this.originalImageURI;
    }

    public CreateDecodeBlindWatermarkTaskShrinkRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public CreateDecodeBlindWatermarkTaskShrinkRequest setSourceURI(String sourceURI) {
        this.sourceURI = sourceURI;
        return this;
    }
    public String getSourceURI() {
        return this.sourceURI;
    }

    public CreateDecodeBlindWatermarkTaskShrinkRequest setStrengthLevel(String strengthLevel) {
        this.strengthLevel = strengthLevel;
        return this;
    }
    public String getStrengthLevel() {
        return this.strengthLevel;
    }

    public CreateDecodeBlindWatermarkTaskShrinkRequest setTargetURI(String targetURI) {
        this.targetURI = targetURI;
        return this;
    }
    public String getTargetURI() {
        return this.targetURI;
    }

    public CreateDecodeBlindWatermarkTaskShrinkRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

    public CreateDecodeBlindWatermarkTaskShrinkRequest setWatermarkType(String watermarkType) {
        this.watermarkType = watermarkType;
        return this;
    }
    public String getWatermarkType() {
        return this.watermarkType;
    }

}
