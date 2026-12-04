// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imagesearch20201214.models;

import com.aliyun.tea.*;

public class AddImageAdvanceRequest extends TeaModel {
    /**
     * <p>The image category. For more information, see <a href="https://help.aliyun.com/document_detail/179184.html">Category reference</a>.</p>
     * <blockquote>
     * <ul>
     * <li>For product image search, if you specify a category, the specified category is used. If you do not specify a category, the system predicts the category. You can obtain the predicted category from the response.
     * &lt;props=&quot;china&quot;&gt;</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li><p>For fabric, trademark, generic, furniture and home decor, and industrial hardware image search, the system sets the category to 88888888 regardless of whether you specify a category.</p>
     * </li>
     * <li><p>For generic image search, the system sets the category to 88888888 regardless of whether you specify a category.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>88888888</p>
     */
    @NameInMap("CategoryId")
    public Integer categoryId;

    /**
     * <p>Specifies whether to perform subject identification. Default value: true.</p>
     * <ul>
     * <li>true: The system performs subject identification and searches based on the identified subject. You can obtain the subject identification result from the response.</li>
     * <li>false: The system does not perform subject identification and searches based on the entire image.</li>
     * </ul>
     * <p>&lt;props=&quot;china&quot;&gt;For fabric image search, this parameter is ignored and the system searches based on the entire image.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Crop")
    public Boolean crop;

    /**
     * <p>The custom content. The content can be up to 4,096 characters in length.</p>
     * <blockquote>
     * <p>This parameter is returned in query results. For example, you can add text such as the image description.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>zidingyi</p>
     */
    @NameInMap("CustomContent")
    public String customContent;

    /**
     * <p>The name of the Image Search instance. The name can be up to 20 characters in length.
     * If you have already purchased an Image Search instance, you can log on to the <a href="https://imagesearch.console.aliyun.com/">Image Search console</a> to view the instance name.
     * If you have not purchased an Image Search instance, refer to <a href="https://help.aliyun.com/document_detail/179178.html">Activate the service</a> and <a href="https://help.aliyun.com/document_detail/66569.html">Create an instance</a>.</p>
     * <blockquote>
     * <p>The instance name is different from the instance ID. Make sure to distinguish between them.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>demoinstance1</p>
     */
    @NameInMap("InstanceName")
    public String instanceName;

    /**
     * <p>The integer attribute. You can use this parameter to filter query results. This parameter is returned in query results.</p>
     * 
     * <strong>example:</strong>
     * <p>22</p>
     */
    @NameInMap("IntAttr")
    public Integer intAttr;

    /**
     * <p>The integer attribute. You can use this parameter to filter query results. This parameter is returned in query results.</p>
     * 
     * <strong>example:</strong>
     * <p>22</p>
     */
    @NameInMap("IntAttr2")
    public Integer intAttr2;

    /**
     * <p>The integer attribute. You can use this parameter to filter query results. This parameter is returned in query results.</p>
     * 
     * <strong>example:</strong>
     * <p>33</p>
     */
    @NameInMap("IntAttr3")
    public Integer intAttr3;

    /**
     * <p>The integer attribute. You can use this parameter to filter query results. This parameter is returned in query results.</p>
     * 
     * <strong>example:</strong>
     * <p>44</p>
     */
    @NameInMap("IntAttr4")
    public Integer intAttr4;

    /**
     * <p>The image content.</p>
     * <ul>
     * <li>The image size cannot exceed 4 MB.</li>
     * <li>Supported image formats: PNG, JPG, JPEG, BMP, GIF, WEBP, TIFF, and PPM.</li>
     * <li>The transmission timeout period cannot exceed 5 seconds.
     * &lt;props=&quot;china&quot;&gt;</li>
     * <li>If the service type is product image search, generic image search, furniture and home decor image search, or industrial hardware image search, the width and height of the image must be greater than or equal to 100 pixels and less than or equal to 4,096 pixels.
     *   If the service type is trademark image search, the width and height of the image must be greater than or equal to 200 pixels and less than 4,096 pixels.
     *  If the service type is fabric image search, the width and height of the image must be greater than or equal to 448 pixels and less than or equal to 4,096 pixels.</li>
     * </ul>
     * <p>&lt;props=&quot;intl&quot;&gt;</p>
     * <ul>
     * <li><p>If the service type is product image search or generic image search, the width and height of the image must be greater than or equal to 100 pixels and less than or equal to 4,096 pixels.</p>
     * </li>
     * <li><p>The image cannot contain rotation information.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li><strong>Call the operation by using an SDK:</strong></li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li>If you use SDK V3, you do not need to specify the PicContent parameter. The SDK encapsulates this parameter into the PicContentObject parameter and automatically converts it to Base64 encoding. For specific examples, refer to <a href="https://help.aliyun.com/document_detail/179188.html">SDK for Java</a>.</li>
     * <li>The SDK does not support passing an image URL directly. SDK V3 provides an alternative method to upload an image by URL. For specific examples, refer to <a href="https://help.aliyun.com/document_detail/179188.html">SDK for Java</a>.</li>
     * <li><strong>Call the operation by using the Alibaba Cloud OpenAPI portal:</strong><ul>
     * <li>If you use the <strong>2019-03-25</strong> version, specify the <strong>Base64</strong> encoding of the image in the <strong>PicContent</strong> parameter.</li>
     * <li>If you use the <strong>2020-12-14</strong> version, click Upload in the <strong>PicContent</strong> parameter to upload the image directly.</li>
     * </ul>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAANSUhEUgAAAPcAAAEVCAYAAAA8d3NuAAAAAXNSR0IArs......RK5CYII=</p>
     */
    @NameInMap("PicContent")
    public java.io.InputStream picContentObject;

    /**
     * <p>The image name. The name can be up to 256 characters in length.</p>
     * <blockquote>
     * <ul>
     * <li>The combination of ProductId and PicName uniquely identifies an image.</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li>If you add images with the same ProductId and PicName multiple times, the last added image overwrites the previously added images.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2092061_1.jpg</p>
     */
    @NameInMap("PicName")
    public String picName;

    /**
     * <p>The product ID. The ID can be up to 256 characters in length.</p>
     * <blockquote>
     * <p>A product can have multiple images.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2092061_1</p>
     */
    @NameInMap("ProductId")
    public String productId;

    /**
     * <p>The subject area of the image. The format is <code>x1,x2,y1,y2</code>, where <code>x1,y1</code> specifies the upper-left corner and <code>x2,y2</code> specifies the lower-right corner.</p>
     * <blockquote>
     * <ul>
     * <li>If you specify the Region parameter, the system searches based on the specified region regardless of the value of the Crop parameter.
     * &lt;props=&quot;china&quot;&gt;</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li><p>For fabric image search, this parameter is ignored and the system searches based on the entire image.</p>
     * </li>
     * <li><p>The Region parameter is unitless and is marked based on the width and height of the image in pixels. If the image is scaled, the value of the Region parameter must be scaled proportionally.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>280,486,232,351</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>The string attribute. The attribute can be up to 128 characters in length. You can use this parameter to filter query results. This parameter is returned in query results.</p>
     * <blockquote>
     * <p>Special characters such as \¥$&amp;% are not supported.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ss</p>
     */
    @NameInMap("StrAttr")
    public String strAttr;

    /**
     * <p>The string attribute. The attribute can be up to 128 characters in length. You can use this parameter to filter query results. This parameter is returned in query results.</p>
     * <blockquote>
     * <p>Special characters such as \¥$&amp;% are not supported.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ss</p>
     */
    @NameInMap("StrAttr2")
    public String strAttr2;

    /**
     * <p>The string attribute. The attribute can be up to 128 characters in length. You can use this parameter to filter query results. This parameter is returned in query results.</p>
     * <blockquote>
     * <p>Special characters such as \¥$&amp;% are not supported.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ss</p>
     */
    @NameInMap("StrAttr3")
    public String strAttr3;

    /**
     * <p>The string attribute. The attribute can be up to 128 characters in length. You can use this parameter to filter query results. This parameter is returned in query results.</p>
     * <blockquote>
     * <p>Special characters such as \¥$&amp;% are not supported.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ss</p>
     */
    @NameInMap("StrAttr4")
    public String strAttr4;

    public static AddImageAdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        AddImageAdvanceRequest self = new AddImageAdvanceRequest();
        return TeaModel.build(map, self);
    }

    public AddImageAdvanceRequest setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
        return this;
    }
    public Integer getCategoryId() {
        return this.categoryId;
    }

    public AddImageAdvanceRequest setCrop(Boolean crop) {
        this.crop = crop;
        return this;
    }
    public Boolean getCrop() {
        return this.crop;
    }

    public AddImageAdvanceRequest setCustomContent(String customContent) {
        this.customContent = customContent;
        return this;
    }
    public String getCustomContent() {
        return this.customContent;
    }

    public AddImageAdvanceRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public AddImageAdvanceRequest setIntAttr(Integer intAttr) {
        this.intAttr = intAttr;
        return this;
    }
    public Integer getIntAttr() {
        return this.intAttr;
    }

    public AddImageAdvanceRequest setIntAttr2(Integer intAttr2) {
        this.intAttr2 = intAttr2;
        return this;
    }
    public Integer getIntAttr2() {
        return this.intAttr2;
    }

    public AddImageAdvanceRequest setIntAttr3(Integer intAttr3) {
        this.intAttr3 = intAttr3;
        return this;
    }
    public Integer getIntAttr3() {
        return this.intAttr3;
    }

    public AddImageAdvanceRequest setIntAttr4(Integer intAttr4) {
        this.intAttr4 = intAttr4;
        return this;
    }
    public Integer getIntAttr4() {
        return this.intAttr4;
    }

    public AddImageAdvanceRequest setPicContentObject(java.io.InputStream picContentObject) {
        this.picContentObject = picContentObject;
        return this;
    }
    public java.io.InputStream getPicContentObject() {
        return this.picContentObject;
    }

    public AddImageAdvanceRequest setPicName(String picName) {
        this.picName = picName;
        return this;
    }
    public String getPicName() {
        return this.picName;
    }

    public AddImageAdvanceRequest setProductId(String productId) {
        this.productId = productId;
        return this;
    }
    public String getProductId() {
        return this.productId;
    }

    public AddImageAdvanceRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public AddImageAdvanceRequest setStrAttr(String strAttr) {
        this.strAttr = strAttr;
        return this;
    }
    public String getStrAttr() {
        return this.strAttr;
    }

    public AddImageAdvanceRequest setStrAttr2(String strAttr2) {
        this.strAttr2 = strAttr2;
        return this;
    }
    public String getStrAttr2() {
        return this.strAttr2;
    }

    public AddImageAdvanceRequest setStrAttr3(String strAttr3) {
        this.strAttr3 = strAttr3;
        return this;
    }
    public String getStrAttr3() {
        return this.strAttr3;
    }

    public AddImageAdvanceRequest setStrAttr4(String strAttr4) {
        this.strAttr4 = strAttr4;
        return this;
    }
    public String getStrAttr4() {
        return this.strAttr4;
    }

}
