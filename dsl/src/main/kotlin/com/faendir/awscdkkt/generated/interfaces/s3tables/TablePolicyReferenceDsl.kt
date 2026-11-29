package com.faendir.awscdkkt.generated.interfaces.s3tables

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.s3tables.TablePolicyReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildTablePolicyReference(initializer: @AwsCdkDsl TablePolicyReference.Builder.() -> Unit = {}): TablePolicyReference = TablePolicyReference.Builder().apply(initializer).build()
