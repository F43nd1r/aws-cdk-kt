package com.faendir.awscdkkt.generated.services.datasync

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.datasync.CfnLocationEFS
import software.amazon.awscdk.services.datasync.CfnLocationEFSProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLocationEFS(
  id: String,
  props: CfnLocationEFSProps,
  initializer: @AwsCdkDsl CfnLocationEFS.() -> Unit = {},
): CfnLocationEFS = CfnLocationEFS(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLocationEFS(id: String, initializer: @AwsCdkDsl CfnLocationEFS.Builder.() -> Unit = {}): CfnLocationEFS = CfnLocationEFS.Builder.create(this, id).apply(initializer).build()
