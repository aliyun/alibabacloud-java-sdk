// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class InsertMediaToSearchLibRequest extends TeaModel {
    /**
     * <p>The information about the image set. This parameter is supported only in IP camera scenarios. The MediaType parameter must be set to video.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;images&quot;: [
     *         &quot;oss://[example-bucket-]/[object_path-]xxx1.jpg&quot;,
     *         &quot;oss://[example-bucket-]/[object_path-]xxx2.jpg&quot;,
     *         &quot;oss://[example-bucket-]/[object_path-]xxx3.jpg&quot;,
     *         &quot;oss://[example-bucket-]/[object_path-]xxx4.jpg&quot;
     *     ]
     * }</p>
     */
    @NameInMap("ImagesInput")
    public String imagesInput;

    /**
     * <p>The URL of the video, audio, or image file to be added to the library. Do not use temporary URLs, and ensure that the source file is accessible.</p>
     * <blockquote>
     * <p>Ensure that the file name is correct and the bucket is in the same region where the API is called. Otherwise, the file may not be found or the API call may fail.</p>
     * <ul>
     * <li>OSS URL (recommended): oss://[bucket name]/[file path], such as oss://[example-bucket-<strong><strong>]/[object_path-</strong></strong>].</li>
     * <li>HTTP URL: a publicly downloadable URL, such as <a href="http://example-test-****.mp4">http://example-test-****.mp4</a>.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://[example-bucket-]/[object_path-]</p>
     */
    @NameInMap("Input")
    public String input;

    /**
     * <p>The ID of the media asset. The ID must be unique. If you do not specify this parameter, the system automatically generates an ID.</p>
     * 
     * <strong>example:</strong>
     * <p>411bed50018971edb60b0764a0ec6***</p>
     */
    @NameInMap("MediaId")
    public String mediaId;

    /**
     * <p>The type of the media asset. Default value: video. Valid values:</p>
     * <ul>
     * <li>video: Video.</li>
     * <li>image: Image.</li>
     * <li>audio: Audio.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>video</p>
     */
    @NameInMap("MediaType")
    public String mediaType;

    /**
     * <p>The information about the media asset. The value is a JSON string. Supported fields:</p>
     * <ul>
     * <li>title: the title, of the String type.</li>
     * <li>customFields: the custom fields, of the JSONObject type. This parameter cannot be modified. Supported sub-fields include intField1 of the Integer type, and strField1 and strField2 of the String type.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;title&quot;:&quot;test&quot;,&quot;customFields&quot;:{&quot;intField1&quot;:12,&quot;strField1&quot;:&quot;abc&quot;}}</p>
     */
    @NameInMap("MsgBody")
    public String msgBody;

    /**
     * <p>The namespace.</p>
     * 
     * <strong>example:</strong>
     * <p>name-1</p>
     */
    @NameInMap("Namespace")
    public String namespace;

    /**
     * <p>The name of the search library. You must call the CreateSearchLib operation to create the search library in advance.</p>
     * 
     * <strong>example:</strong>
     * <p>test1</p>
     */
    @NameInMap("SearchLibName")
    public String searchLibName;

    public static InsertMediaToSearchLibRequest build(java.util.Map<String, ?> map) throws Exception {
        InsertMediaToSearchLibRequest self = new InsertMediaToSearchLibRequest();
        return TeaModel.build(map, self);
    }

    public InsertMediaToSearchLibRequest setImagesInput(String imagesInput) {
        this.imagesInput = imagesInput;
        return this;
    }
    public String getImagesInput() {
        return this.imagesInput;
    }

    public InsertMediaToSearchLibRequest setInput(String input) {
        this.input = input;
        return this;
    }
    public String getInput() {
        return this.input;
    }

    public InsertMediaToSearchLibRequest setMediaId(String mediaId) {
        this.mediaId = mediaId;
        return this;
    }
    public String getMediaId() {
        return this.mediaId;
    }

    public InsertMediaToSearchLibRequest setMediaType(String mediaType) {
        this.mediaType = mediaType;
        return this;
    }
    public String getMediaType() {
        return this.mediaType;
    }

    public InsertMediaToSearchLibRequest setMsgBody(String msgBody) {
        this.msgBody = msgBody;
        return this;
    }
    public String getMsgBody() {
        return this.msgBody;
    }

    public InsertMediaToSearchLibRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public InsertMediaToSearchLibRequest setSearchLibName(String searchLibName) {
        this.searchLibName = searchLibName;
        return this;
    }
    public String getSearchLibName() {
        return this.searchLibName;
    }

}
