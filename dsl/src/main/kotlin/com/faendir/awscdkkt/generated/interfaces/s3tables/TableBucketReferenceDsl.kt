package com.faendir.awscdkkt.generated.interfaces.s3tables

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.s3tables.TableBucketReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildTableBucketReference(initializer: @AwsCdkDsl TableBucketReference.Builder.() -> Unit = {}): TableBucketReference = TableBucketReference.Builder().apply(initializer).build()
