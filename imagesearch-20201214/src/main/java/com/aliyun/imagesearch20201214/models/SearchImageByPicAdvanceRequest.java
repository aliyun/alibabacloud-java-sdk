// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imagesearch20201214.models;

import com.aliyun.tea.*;

public class SearchImageByPicAdvanceRequest extends TeaModel {
    /**
     * <p>The product category. For more information, see <a href="https://help.aliyun.com/document_detail/179184.html">Category reference</a>.</p>
     * <ul>
     * <li>For product image search, if you specify a category, the specified category is used. If you do not specify a category, the system predicts the category. You can obtain the predicted category from the response.
     * &lt;props=&quot;china&quot;&gt;</li>
     * <li>For fabric, trademark, generic furniture and home, and industrial hardware image search, the system sets the category to 88888888 regardless of whether you specify a category.</li>
     * </ul>
     * <p>&lt;props=&quot;intl&quot;&gt;</p>
     * <ul>
     * <li>For generic image search, the system sets the category to 88888888 regardless of whether you specify a category.</li>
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
     * <li>If you set this parameter to true, the system performs subject identification and searches for images based on the identified subject. You can obtain the subject identification result from the response.</li>
     * <li>If you set this parameter to false, the system does not perform subject identification and searches for images based on the entire image.
     * &lt;props=&quot;china&quot;&gt;</li>
     * <li>For fabric image search, this parameter is ignored, and the system searches for images based on the entire image.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Crop")
    public Boolean crop;

    /**
     * <p>Specifies whether to deduplicate data based on the ProductId field during the search.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DistinctProductId")
    public Boolean distinctProductId;

    /**
     * <p>The filter condition. The int_attr field supports the following operators: in, not in, greater than (&gt;), greater than or equal to (&gt;=), less than (&lt;), less than or equal to (&lt;=), and equal to (=). The str_attr field supports the following operators: in, not in, equal to (=), and not equal to (!=). You can use AND and OR to connect multiple conditions.
     * Examples:</p>
     * <ul>
     * <li>int_attr &gt;= 100</li>
     * <li>str_attr != &quot;value1&quot;</li>
     * <li>int_attr = 1000 AND str_attr = &quot;value1&quot;</li>
     * </ul>
     * <blockquote>
     * <p>The filter condition can be up to 4,096 characters in length.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>int_attr=1000 AND str_attr=&quot;value1&quot;</p>
     */
    @NameInMap("Filter")
    public String filter;

    /**
     * <p>The name of the Image Search instance. The name can be up to 20 characters in length.
     * If you have purchased an Image Search instance, you can log on to the <a href="https://imagesearch.console.aliyun.com/">Image Search console</a> to view the instance name.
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
     * <p>The number of results to return. Valid values: 1 to 100. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Num")
    public Integer num;

    /**
     * <p>The image content.</p>
     * <ul>
     * <li>The image size cannot exceed 4 MB.</li>
     * <li>Supported image formats: PNG, JPG, JPEG, BMP, GIF, WEBP, TIFF, and PPM.</li>
     * <li>The transmission timeout period cannot exceed 5 seconds.
     * &lt;props=&quot;china&quot;&gt;</li>
     * <li>If the service type is product image search, generic image search, furniture and home image search, or industrial hardware image search, the image width and height must be between 100 and 4,096 pixels.
     * If the service type is trademark image search, the image width and height must be between 200 and 4,096 pixels.
     * If the service type is fabric image search, the image width and height must be between 448 and 4,096 pixels.</li>
     * </ul>
     * <p>&lt;props=&quot;intl&quot;&gt;</p>
     * <ul>
     * <li><p>If the service type is product image search or generic image search, the image width and height must be between 100 and 4,096 pixels.</p>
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
     * <li>If you use the V3 SDK, you do not need to specify the PicContent parameter. The SDK encapsulates this parameter into the PicContentObject parameter and automatically converts it to Base64 encoding. For specific examples, refer to <a href="https://help.aliyun.com/document_detail/179188.html">Java SDK</a>.</li>
     * <li>The SDK does not support passing an image URL directly. The V3 SDK provides an alternative method to upload an image by URL. For specific examples, refer to <a href="https://help.aliyun.com/document_detail/179188.html">Java SDK</a>.</li>
     * <li><strong>Call the operation by using the Alibaba Cloud OpenAPI portal:</strong><ul>
     * <li>If you use the <strong>2019-03-25</strong> version, enter the <strong>Base64</strong> encoding of the image in the <strong>PicContent</strong> parameter.</li>
     * <li>If you use the <strong>2020-12-14</strong> version, click to upload the image directly in the <strong>PicContent</strong> parameter.</li>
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
     * <p>The subject area of the image. The format is <code>x1,x2,y1,y2</code>, where <code>x1,y1</code> represents the upper-left corner and <code>x2,y2</code> represents the lower-right corner.</p>
     * <blockquote>
     * <ul>
     * <li>If you specify the Region parameter, the system searches for images based on the specified region regardless of the value of the Crop parameter.
     * &lt;props=&quot;china&quot;&gt;</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li>For fabric image search, this parameter is ignored, and the system searches for images based on the entire image.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>280,486,232,351</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>The similarity score threshold. If you specify this parameter, only the information about images whose similarity scores are greater than or equal to the threshold is returned. Valid values: 0.00 to 1.00. The value can be accurate to two decimal places. Default value: 0.00.</p>
     * 
     * <strong>example:</strong>
     * <p>0.50</p>
     */
    @NameInMap("ScoreThreshold")
    public String scoreThreshold;

    /**
     * <p>The starting position of the results to return. Valid values: 0 to 499. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Start")
    public Integer start;

    public static SearchImageByPicAdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        SearchImageByPicAdvanceRequest self = new SearchImageByPicAdvanceRequest();
        return TeaModel.build(map, self);
    }

    public SearchImageByPicAdvanceRequest setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
        return this;
    }
    public Integer getCategoryId() {
        return this.categoryId;
    }

    public SearchImageByPicAdvanceRequest setCrop(Boolean crop) {
        this.crop = crop;
        return this;
    }
    public Boolean getCrop() {
        return this.crop;
    }

    public SearchImageByPicAdvanceRequest setDistinctProductId(Boolean distinctProductId) {
        this.distinctProductId = distinctProductId;
        return this;
    }
    public Boolean getDistinctProductId() {
        return this.distinctProductId;
    }

    public SearchImageByPicAdvanceRequest setFilter(String filter) {
        this.filter = filter;
        return this;
    }
    public String getFilter() {
        return this.filter;
    }

    public SearchImageByPicAdvanceRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public SearchImageByPicAdvanceRequest setNum(Integer num) {
        this.num = num;
        return this;
    }
    public Integer getNum() {
        return this.num;
    }

    public SearchImageByPicAdvanceRequest setPicContentObject(java.io.InputStream picContentObject) {
        this.picContentObject = picContentObject;
        return this;
    }
    public java.io.InputStream getPicContentObject() {
        return this.picContentObject;
    }

    public SearchImageByPicAdvanceRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public SearchImageByPicAdvanceRequest setScoreThreshold(String scoreThreshold) {
        this.scoreThreshold = scoreThreshold;
        return this;
    }
    public String getScoreThreshold() {
        return this.scoreThreshold;
    }

    public SearchImageByPicAdvanceRequest setStart(Integer start) {
        this.start = start;
        return this;
    }
    public Integer getStart() {
        return this.start;
    }

}
