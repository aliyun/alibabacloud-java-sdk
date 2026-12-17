// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class AddSmarttagTemplateRequest extends TeaModel {
    /**
     * <p>The analysis types. You can select multiple types and separate them with commas (,). The following types are supported: </p>
     * <blockquote>
     * <p>Make sure that the file to be analyzed contains the results of the selected analysis types. Otherwise, the query result may be empty. For example, if you select ocr as the analysis type but the uploaded image does not contain OCR results, an empty result is returned.</p>
     * </blockquote>
     * <ul>
     * <li><strong>ocr</strong>: recognizes labels from text in images.</li>
     * <li><strong>asr</strong>: recognizes labels from audio speech.</li>
     * <li><strong>classification</strong>: video categorization.</li>
     * <li><strong>shows</strong>: recognizes TV shows in videos.</li>
     * <li><strong>face</strong>: recognizes faces in videos or images.</li>
     * <li><strong>role</strong>: recognizes character roles in videos.</li>
     * <li><strong>object</strong>: recognizes objects in videos.</li>
     * <li><strong>tvstation</strong>: recognizes TV station logos in videos.</li>
     * <li><strong>action</strong>: recognizes action events in videos.</li>
     * <li><strong>emotion</strong>: recognizes facial expressions in videos.</li>
     * <li><strong>landmark</strong>: recognizes landmarks in videos.</li>
     * <li><strong>scene</strong>: recognizes scenarios in videos.</li>
     * <li><strong>movieIp</strong>: recognizes movie IPs in videos. This type is currently supported only in the China (Beijing) region.</li>
     * <li><strong>subtitle</strong>: caption fetch feature.</li>
     * </ul>
     * <p>The mapping between analysis types and billable items is as follows:</p>
     * <blockquote>
     * <p>Fees are generated for the analysis types enabled by configuring the smart tagging feature through this operation. For billing standards, see <a href="https://help.aliyun.com/document_detail/299952.html">Billable items</a>.</p>
     * </blockquote>
     * <ul>
     * <li>Video categorization and structured labels: All analysis types except face, ocr, and asr belong to this billable item. Fees are not accumulated.</li>
     * <li>Video face recognition: enabled when face is selected.</li>
     * <li>Video text recognition labels: enabled when ocr is selected.</li>
     * <li>Video speech recognition labels: enabled when asr is selected.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ocr</p>
     */
    @NameInMap("AnalyseTypes")
    public String analyseTypes;

    /**
     * <p>The IDs of the face libraries used for recognition. You can select multiple IDs and separate them with commas (,). You can specify system face library IDs and custom face library IDs. The system face library IDs are as follows:</p>
     * <ul>
     * <li><strong>celebrity</strong>: celebrities.</li>
     * <li><strong>politician</strong>: political figures.</li>
     * <li><strong>sensitive</strong>: sensitive figures.</li>
     * </ul>
     * <p>For custom face library IDs, see <a href="https://help.aliyun.com/document_detail/187777.html">Register custom faces</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>celebrity</p>
     */
    @NameInMap("FaceCategoryIds")
    public String faceCategoryIds;

    /**
     * <p>The parameters of the face algorithm in JSON string format. Currently, you can adjust the face detection threshold and face recognition threshold.</p>
     * <ul>
     * <li><p><strong>faceDetThreshold</strong>: the face detection threshold. The default value is 0.999. This parameter takes effect only for unknown face analysis.</p>
     * </li>
     * <li><p><strong>faceRegThreshold</strong>: the face recognition threshold. The default value is 0.9.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{ &quot;faceDetThreshold&quot;:0.999, &quot;faceRegThreshold&quot;:0.9 }</p>
     */
    @NameInMap("FaceCustomParamsConfig")
    public String faceCustomParamsConfig;

    /**
     * <p>The industry of the file to be analyzed. Default value: <strong>common</strong> (general industry). Select an appropriate industry so that the system can match the algorithm combinations suitable for the industry in the background. Valid values: </p>
     * <ul>
     * <li><strong>microVideo</strong>: short video industry.</li>
     * <li><strong>common</strong>: general industry.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>common</p>
     */
    @NameInMap("Industry")
    public String industry;

    /**
     * <p>Specifies whether to set the template as the default template. If the template is set as the default template and no transcoding template is specified during transcoding, the default template is used. Valid values: <strong>true</strong> and <strong>false</strong>. Default value: <strong>false</strong>. An Alibaba Cloud account can have only one default template. An error is reported if you set multiple default templates.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsDefault")
    public Boolean isDefault;

    /**
     * <p>The keyword tag configuration. The <strong>type</strong> field specifies the part-of-speech categories. You can select multiple categories and separate them with commas (,). The following categories are supported:</p>
     * <ul>
     * <li><p><strong>name</strong>: person name.</p>
     * </li>
     * <li><p><strong>location</strong>: location name.</p>
     * </li>
     * <li><p><strong>organization</strong>: organization name.</p>
     * </li>
     * <li><p><strong>other</strong>: other.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>If KeywordConfig is not passed, the Keyword field is invalid (not a JSON string), KeywordsConfig does not contain the type field, or the type field is invalid, keywords of all types are returned by default.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>&quot;type&quot;: &quot;name,location,organization,other&quot; }</p>
     */
    @NameInMap("KeywordConfig")
    public String keywordConfig;

    /**
     * <p>The scope of knowledge graph information fields recognized in the returned tag results in Smart Tagging 2.0 and 2.0-custom modes. For more information about knowledge graph information, see <a href="https://help.aliyun.com/document_detail/356383.html">Knowledge graph fields in smart tagging operations</a>. If this parameter is not specified, is empty, or is invalid (not a JSON string), the following fields are returned by default:</p>
     * <ul>
     * <li><p>movie:</p>
     * <ul>
     * <li><p>name: the IP name.</p>
     * </li>
     * <li><p>alias: the IP alias.</p>
     * </li>
     * <li><p>chnl: the category.</p>
     * </li>
     * <li><p>genre: the genre.</p>
     * </li>
     * <li><p>country: the producing country or region.</p>
     * </li>
     * <li><p>language: the language.</p>
     * </li>
     * <li><p>releaseYear: the release year.</p>
     * </li>
     * </ul>
     * </li>
     * <li><p>music:</p>
     * <ul>
     * <li>songName: the song name.</li>
     * <li>artistName: the artist name.</li>
     * <li>artistArea: the region of the artist, such as Chinese, Japanese, Korean, European and American, or other.</li>
     * <li>albumName: the album name.</li>
     * </ul>
     * </li>
     * <li><p>person:</p>
     * <ul>
     * <li>name: the name.</li>
     * <li>gender: the gender.</li>
     * <li>citizenship: the citizenship.</li>
     * <li>occupation: the occupation.</li>
     * <li>classification: the classification.</li>
     * <li>nationality: the nationality.</li>
     * <li>birthPlace: the birthplace.</li>
     * <li>birthDate: the birth date.</li>
     * </ul>
     * </li>
     * <li><p>landmark:</p>
     * <ul>
     * <li>name: the name.</li>
     * <li>nameEn: the English name.</li>
     * <li>description: the description.</li>
     * <li>address: the address.</li>
     * </ul>
     * </li>
     * <li><p>item:</p>
     * <ul>
     * <li>brandName: the brand name.</li>
     * <li>finegrainName: the fine-grained description.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{ &quot;movie&quot;:&quot;name,alias,chnl,genre&quot;, &quot;music&quot;:&quot;songName,artistName&quot;, &quot;person&quot;:&quot;name,gender&quot; }</p>
     */
    @NameInMap("KnowledgeConfig")
    public String knowledgeConfig;

    /**
     * <p>The IDs of the custom tag libraries used for recognition. You can select multiple IDs and separate them with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>ab<em><strong>cd,ef</strong></em>hi</p>
     */
    @NameInMap("LabelCustomCategoryIds")
    public String labelCustomCategoryIds;

    /**
     * <p>The parameter settings for additional custom label libraries. Currently, only threshold settings are supported.
     * {&quot;threshold&quot;: xxx}</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;threshold&quot;: 0.4}</p>
     */
    @NameInMap("LabelCustomParamsConfig")
    public String labelCustomParamsConfig;

    /**
     * <p>The tagging type. The following types are supported:</p>
     * <ul>
     * <li><p><strong>auto</strong>: machine tagging.</p>
     * </li>
     * <li><p><strong>hmi</strong>: human-machine collaboration.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>hmi</p>
     */
    @NameInMap("LabelType")
    public String labelType;

    /**
     * <p>The smart tagging version. Default value: 1.0. Valid values:</p>
     * <ul>
     * <li><p>1.0: Smart Tagging 1.0.</p>
     * </li>
     * <li><p>2.0: Smart Tagging 2.0 (CPV tags).</p>
     * </li>
     * <li><p>2.0-custom: Smart Tagging 2.0-custom (custom model for CPV tags).</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1.0</p>
     */
    @NameInMap("LabelVersion")
    public String labelVersion;

    /**
     * <p>The IDs of the landmark libraries used for recognition. You can select multiple IDs and separate them with commas (,). You can specify system landmark library IDs and custom landmark library IDs. The system landmark library IDs are as follows:</p>
     * <ul>
     * <li>common: general.</li>
     * </ul>
     * <p>For custom landmark library IDs, see <a href="https://help.aliyun.com/document_detail/451182.html">Register custom entity photos</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>common</p>
     */
    @NameInMap("LandmarkGroupIds")
    public String landmarkGroupIds;

    /**
     * <p>The IDs of the object libraries used for recognition. You can select multiple IDs and separate them with commas (,). You can specify system object library IDs and custom object library IDs. The system object library IDs are as follows:</p>
     * <ul>
     * <li><p><strong>general</strong>: general.</p>
     * </li>
     * <li><p><strong>item</strong>: commodities.</p>
     * </li>
     * <li><p><strong>weapon</strong>: weapons.</p>
     * </li>
     * <li><p><strong>animal</strong>: animals.</p>
     * </li>
     * </ul>
     * <p>For custom object library IDs, see <a href="https://help.aliyun.com/document_detail/451180.html">Register custom entities</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>general,item,weapon,animal</p>
     */
    @NameInMap("ObjectGroupIds")
    public String objectGroupIds;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The scenarios of the file to be analyzed. Select appropriate scenarios so that the system can match the applicable algorithm combinations in the background. Valid values:</p>
     * <ul>
     * <li><p><strong>search</strong>: search scenario.</p>
     * </li>
     * <li><p><strong>recommend</strong>: recommendation scenario.</p>
     * </li>
     * <li><p>Default value: <strong>search</strong>.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>search</p>
     */
    @NameInMap("Scene")
    public String scene;

    /**
     * <p>The smart tagging template configuration, passed as a JSON string. Configuration items include the industry, scenarios, and analysis types. The passed configuration items overwrite the corresponding original configurations in the template.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Industry&quot;:&quot;common&quot;,&quot;Scene&quot;:&quot;search&quot;,&quot;AnalyseTypes&quot;:&quot;ocr,asr,nlp&quot;}</p>
     */
    @NameInMap("TemplateConfig")
    public String templateConfig;

    /**
     * <p>The custom template name. The name can contain Chinese and English characters and must be up to 120 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>template-example-****</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    public static AddSmarttagTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        AddSmarttagTemplateRequest self = new AddSmarttagTemplateRequest();
        return TeaModel.build(map, self);
    }

    public AddSmarttagTemplateRequest setAnalyseTypes(String analyseTypes) {
        this.analyseTypes = analyseTypes;
        return this;
    }
    public String getAnalyseTypes() {
        return this.analyseTypes;
    }

    public AddSmarttagTemplateRequest setFaceCategoryIds(String faceCategoryIds) {
        this.faceCategoryIds = faceCategoryIds;
        return this;
    }
    public String getFaceCategoryIds() {
        return this.faceCategoryIds;
    }

    public AddSmarttagTemplateRequest setFaceCustomParamsConfig(String faceCustomParamsConfig) {
        this.faceCustomParamsConfig = faceCustomParamsConfig;
        return this;
    }
    public String getFaceCustomParamsConfig() {
        return this.faceCustomParamsConfig;
    }

    public AddSmarttagTemplateRequest setIndustry(String industry) {
        this.industry = industry;
        return this;
    }
    public String getIndustry() {
        return this.industry;
    }

    public AddSmarttagTemplateRequest setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }
    public Boolean getIsDefault() {
        return this.isDefault;
    }

    public AddSmarttagTemplateRequest setKeywordConfig(String keywordConfig) {
        this.keywordConfig = keywordConfig;
        return this;
    }
    public String getKeywordConfig() {
        return this.keywordConfig;
    }

    public AddSmarttagTemplateRequest setKnowledgeConfig(String knowledgeConfig) {
        this.knowledgeConfig = knowledgeConfig;
        return this;
    }
    public String getKnowledgeConfig() {
        return this.knowledgeConfig;
    }

    public AddSmarttagTemplateRequest setLabelCustomCategoryIds(String labelCustomCategoryIds) {
        this.labelCustomCategoryIds = labelCustomCategoryIds;
        return this;
    }
    public String getLabelCustomCategoryIds() {
        return this.labelCustomCategoryIds;
    }

    public AddSmarttagTemplateRequest setLabelCustomParamsConfig(String labelCustomParamsConfig) {
        this.labelCustomParamsConfig = labelCustomParamsConfig;
        return this;
    }
    public String getLabelCustomParamsConfig() {
        return this.labelCustomParamsConfig;
    }

    public AddSmarttagTemplateRequest setLabelType(String labelType) {
        this.labelType = labelType;
        return this;
    }
    public String getLabelType() {
        return this.labelType;
    }

    public AddSmarttagTemplateRequest setLabelVersion(String labelVersion) {
        this.labelVersion = labelVersion;
        return this;
    }
    public String getLabelVersion() {
        return this.labelVersion;
    }

    public AddSmarttagTemplateRequest setLandmarkGroupIds(String landmarkGroupIds) {
        this.landmarkGroupIds = landmarkGroupIds;
        return this;
    }
    public String getLandmarkGroupIds() {
        return this.landmarkGroupIds;
    }

    public AddSmarttagTemplateRequest setObjectGroupIds(String objectGroupIds) {
        this.objectGroupIds = objectGroupIds;
        return this;
    }
    public String getObjectGroupIds() {
        return this.objectGroupIds;
    }

    public AddSmarttagTemplateRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public AddSmarttagTemplateRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public AddSmarttagTemplateRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public AddSmarttagTemplateRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public AddSmarttagTemplateRequest setScene(String scene) {
        this.scene = scene;
        return this;
    }
    public String getScene() {
        return this.scene;
    }

    public AddSmarttagTemplateRequest setTemplateConfig(String templateConfig) {
        this.templateConfig = templateConfig;
        return this;
    }
    public String getTemplateConfig() {
        return this.templateConfig;
    }

    public AddSmarttagTemplateRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

}
