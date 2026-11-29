package com.faendir.awscdkkt.generated.services.storagegateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.storagegateway.CfnSMBFileShare
import software.amazon.awscdk.services.storagegateway.CfnSMBFileShareProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSMBFileShare(
  id: String,
  props: CfnSMBFileShareProps,
  initializer: @AwsCdkDsl CfnSMBFileShare.() -> Unit = {},
): CfnSMBFileShare = CfnSMBFileShare(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSMBFileShare(id: String, initializer: @AwsCdkDsl CfnSMBFileShare.Builder.() -> Unit = {}): CfnSMBFileShare = CfnSMBFileShare.Builder.create(this, id).apply(initializer).build()
