// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class InputFile extends TeaModel {
    /**
     * <p>The list of address information.</p>
     * <blockquote>
     * <p>Notice: This field takes effect only for the UpdateFileMeta and BatchUpdateFileMeta operations.</notice></p>
     * </blockquote>
     */
    @NameInMap("Addresses")
    public java.util.List<Address> addresses;

    /**
     * <p>The album.</p>
     * 
     * <strong>example:</strong>
     * <p>FirstAlbum</p>
     */
    @NameInMap("Album")
    public String album;

    /**
     * <p>The album artist.</p>
     * 
     * <strong>example:</strong>
     * <p>Jane</p>
     */
    @NameInMap("AlbumArtist")
    public String albumArtist;

    /**
     * <p>The artist.</p>
     * 
     * <strong>example:</strong>
     * <p>Jane</p>
     */
    @NameInMap("Artist")
    public String artist;

    /**
     * <p>The composer.</p>
     * 
     * <strong>example:</strong>
     * <p>Jane</p>
     */
    @NameInMap("Composer")
    public String composer;

    /**
     * <p>Optional. Leave this field empty in most cases. The content type (MIME type) of the file.</p>
     * 
     * <strong>example:</strong>
     * <p>image/jpeg</p>
     */
    @NameInMap("ContentType")
    public String contentType;

    /**
     * <p>Optional. The custom ID of the file. After the file is indexed into the dataset, this ID is stored as an attribute of the row metadata to associate and map the file with your business system. You can specify this value based on your business requirements, such as associating a URI with an ID in your system. Specify a globally unique value.</p>
     * <p>During queries, this field supports prefix queries and sorting. For more information, see <a href="https://help.aliyun.com/document_detail/2743991.html">Supported fields and operators</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>member-image-id-0001</p>
     */
    @NameInMap("CustomId")
    public String customId;

    /**
     * <p>Optional. The list of custom labels for the file. This field stores custom key names and key-value pairs for your business. You can use these labels as filters during queries. For more information, see <a href="https://help.aliyun.com/document_detail/2743991.html">Supported fields and operators</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *       &quot;MemberName&quot;: &quot;Tim&quot;,
     *       &quot;Enabled&quot;: &quot;True&quot;,
     *       &quot;ItemCount&quot;: &quot;10&quot;
     * }</p>
     */
    @NameInMap("CustomLabels")
    public java.util.Map<String, ?> customLabels;

    /**
     * <p>Optional. The list of figures to be updated. This field is used to remove a figure from a figure group or modify a figure group. For more information, see <a href="https://help.aliyun.com/document_detail/477175.html">Face clustering</a>.</p>
     * <blockquote>
     * <p>Notice: This field takes effect only for the UpdateFileMeta and BatchUpdateFileMeta operations.</notice></p>
     * </blockquote>
     */
    @NameInMap("Figures")
    public java.util.List<InputFileFigures> figures;

    /**
     * <p>Optional. Leave this field empty in most cases. The hash value of the file. This field is required only when the URI is a PDS URI.</p>
     * 
     * <strong>example:</strong>
     * <p>1d9c280a7c4f67f7ef873e28449dbe17</p>
     */
    @NameInMap("FileHash")
    public String fileHash;

    /**
     * <p>The list of intelligent labels.</p>
     * <blockquote>
     * <p>Notice: This field takes effect only for the UpdateFileMeta and BatchUpdateFileMeta operations.</notice></p>
     * </blockquote>
     */
    @NameInMap("Labels")
    public java.util.List<Label> labels;

    /**
     * <p>The GPS latitude and longitude information.</p>
     * 
     * <strong>example:</strong>
     * <p>30.134390,120.074997</p>
     */
    @NameInMap("LatLong")
    public String latLong;

    /**
     * <p>Optional. Leave this field empty in most cases. The media type of the file.</p>
     * 
     * <strong>example:</strong>
     * <p>image</p>
     */
    @NameInMap("MediaType")
    public String mediaType;

    /**
     * <p>Optional. Leave this field empty in most cases. The path of the OSS file. This field is optional only when the URI is a PDS URI.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://test-bucket/test-object.jpg</p>
     */
    @NameInMap("OSSURI")
    public String OSSURI;

    /**
     * <p>The performer.</p>
     * 
     * <strong>example:</strong>
     * <p>Jane</p>
     */
    @NameInMap("Performer")
    public String performer;

    /**
     * <p>The time when the photo was taken.</p>
     * 
     * <strong>example:</strong>
     * <p>2021-06-29T14:50:13.011643661+08:00</p>
     */
    @NameInMap("ProduceTime")
    public String produceTime;

    /**
     * <p>The title of the file.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Title")
    public String title;

    /**
     * <p>Required. The URI of the file object to be indexed or whose metadata is to be updated in the current request. OSS and PDS URIs are supported.</p>
     * <p>The format of an OSS URI is <code>oss://${Bucket}/${Object}</code>, where <code>${Bucket}</code> is the name of the OSS bucket that resides in the same region as the current project, and <code>${Object}</code> is the full path of the file including the file name extension.</p>
     * <p>The format of a PDS URI is <code>pds://domains/${domain}/drives/${drive}/files/${file}/revisions/${revision}</code>.</p>
     * <blockquote>
     * <p>Notice: URIs that start with <code>HTTP</code> are not supported.</notice></p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>oss://test-bucket/test-object</p>
     */
    @NameInMap("URI")
    public String URI;

    public static InputFile build(java.util.Map<String, ?> map) throws Exception {
        InputFile self = new InputFile();
        return TeaModel.build(map, self);
    }

    public InputFile setAddresses(java.util.List<Address> addresses) {
        this.addresses = addresses;
        return this;
    }
    public java.util.List<Address> getAddresses() {
        return this.addresses;
    }

    public InputFile setAlbum(String album) {
        this.album = album;
        return this;
    }
    public String getAlbum() {
        return this.album;
    }

    public InputFile setAlbumArtist(String albumArtist) {
        this.albumArtist = albumArtist;
        return this;
    }
    public String getAlbumArtist() {
        return this.albumArtist;
    }

    public InputFile setArtist(String artist) {
        this.artist = artist;
        return this;
    }
    public String getArtist() {
        return this.artist;
    }

    public InputFile setComposer(String composer) {
        this.composer = composer;
        return this;
    }
    public String getComposer() {
        return this.composer;
    }

    public InputFile setContentType(String contentType) {
        this.contentType = contentType;
        return this;
    }
    public String getContentType() {
        return this.contentType;
    }

    public InputFile setCustomId(String customId) {
        this.customId = customId;
        return this;
    }
    public String getCustomId() {
        return this.customId;
    }

    public InputFile setCustomLabels(java.util.Map<String, ?> customLabels) {
        this.customLabels = customLabels;
        return this;
    }
    public java.util.Map<String, ?> getCustomLabels() {
        return this.customLabels;
    }

    public InputFile setFigures(java.util.List<InputFileFigures> figures) {
        this.figures = figures;
        return this;
    }
    public java.util.List<InputFileFigures> getFigures() {
        return this.figures;
    }

    public InputFile setFileHash(String fileHash) {
        this.fileHash = fileHash;
        return this;
    }
    public String getFileHash() {
        return this.fileHash;
    }

    public InputFile setLabels(java.util.List<Label> labels) {
        this.labels = labels;
        return this;
    }
    public java.util.List<Label> getLabels() {
        return this.labels;
    }

    public InputFile setLatLong(String latLong) {
        this.latLong = latLong;
        return this;
    }
    public String getLatLong() {
        return this.latLong;
    }

    public InputFile setMediaType(String mediaType) {
        this.mediaType = mediaType;
        return this;
    }
    public String getMediaType() {
        return this.mediaType;
    }

    public InputFile setOSSURI(String OSSURI) {
        this.OSSURI = OSSURI;
        return this;
    }
    public String getOSSURI() {
        return this.OSSURI;
    }

    public InputFile setPerformer(String performer) {
        this.performer = performer;
        return this;
    }
    public String getPerformer() {
        return this.performer;
    }

    public InputFile setProduceTime(String produceTime) {
        this.produceTime = produceTime;
        return this;
    }
    public String getProduceTime() {
        return this.produceTime;
    }

    public InputFile setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public InputFile setURI(String URI) {
        this.URI = URI;
        return this;
    }
    public String getURI() {
        return this.URI;
    }

    public static class InputFileFigures extends TeaModel {
        /**
         * <p>The ID of the figure cluster. This includes the following reserved special cluster ID names:</p>
         * <ul>
         * <li><p>figure-cluster-id-independent: The face does not have a suitable group at the moment. When new images are added to the dataset and face clustering is performed, this face may be assigned to a group.</p>
         * </li>
         * <li><p>figure-cluster-id-unavailable: The face has not been clustered yet. That is, face clustering has not been performed after new images are added to the dataset.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Cluster-dbe72fec-b84c-4ab6-885b-3678e64****</p>
         */
        @NameInMap("FigureClusterId")
        public String figureClusterId;

        /**
         * <p>The ID of the figure object.</p>
         * 
         * <strong>example:</strong>
         * <p>2cb3c51e-b406-4b0c-af1b-897d88e1****</p>
         */
        @NameInMap("FigureId")
        public String figureId;

        /**
         * <p>The figure type. Set this field to the fixed value <code>face</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>face</p>
         */
        @NameInMap("FigureType")
        public String figureType;

        public static InputFileFigures build(java.util.Map<String, ?> map) throws Exception {
            InputFileFigures self = new InputFileFigures();
            return TeaModel.build(map, self);
        }

        public InputFileFigures setFigureClusterId(String figureClusterId) {
            this.figureClusterId = figureClusterId;
            return this;
        }
        public String getFigureClusterId() {
            return this.figureClusterId;
        }

        public InputFileFigures setFigureId(String figureId) {
            this.figureId = figureId;
            return this;
        }
        public String getFigureId() {
            return this.figureId;
        }

        public InputFileFigures setFigureType(String figureType) {
            this.figureType = figureType;
            return this;
        }
        public String getFigureType() {
            return this.figureType;
        }

    }

}
