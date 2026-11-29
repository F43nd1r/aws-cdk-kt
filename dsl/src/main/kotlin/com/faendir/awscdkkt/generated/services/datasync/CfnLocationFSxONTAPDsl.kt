package com.faendir.awscdkkt.generated.services.datasync

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.datasync.CfnLocationFSxONTAP
import software.amazon.awscdk.services.datasync.CfnLocationFSxONTAPProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLocationFSxONTAP(
  id: String,
  props: CfnLocationFSxONTAPProps,
  initializer: @AwsCdkDsl CfnLocationFSxONTAP.() -> Unit = {},
): CfnLocationFSxONTAP = CfnLocationFSxONTAP(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLocationFSxONTAP(id: String, initializer: @AwsCdkDsl CfnLocationFSxONTAP.Builder.() -> Unit = {}): CfnLocationFSxONTAP = CfnLocationFSxONTAP.Builder.create(this, id).apply(initializer).build()
