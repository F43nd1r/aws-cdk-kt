package com.faendir.awscdkkt.generated.services.storagegateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.storagegateway.CfnNFSFileShare
import software.amazon.awscdk.services.storagegateway.CfnNFSFileShareProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnNFSFileShare(
  id: String,
  props: CfnNFSFileShareProps,
  initializer: @AwsCdkDsl CfnNFSFileShare.() -> Unit = {},
): CfnNFSFileShare = CfnNFSFileShare(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnNFSFileShare(id: String, initializer: @AwsCdkDsl CfnNFSFileShare.Builder.() -> Unit = {}): CfnNFSFileShare = CfnNFSFileShare.Builder.create(this, id).apply(initializer).build()
